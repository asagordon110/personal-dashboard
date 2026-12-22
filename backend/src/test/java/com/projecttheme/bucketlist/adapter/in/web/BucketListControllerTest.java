package com.projecttheme.bucketlist.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.bucketlist.application.port.in.AddBucketListItem;
import com.projecttheme.bucketlist.application.port.in.GetBucketList;
import com.projecttheme.bucketlist.application.port.in.ToggleBucketListItem;
import com.projecttheme.bucketlist.domain.BucketListItem;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(BucketListController.class)
class BucketListControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetBucketList getBucketList;

  @MockitoBean private AddBucketListItem addBucketListItem;

  @MockitoBean private ToggleBucketListItem toggleBucketListItem;

  @Test
  void listsItems() {
    given(getBucketList.getBucketList())
        .willReturn(
            List.of(new BucketListItem(1, "Visit Japan", false, LocalDate.of(2026, 12, 22))));

    create(mockMvc)
        .get()
        .uri("/bucket-list")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$[0].description")
        .isEqualTo("Visit Japan");
  }

  @Test
  void addsAnItem() {
    given(addBucketListItem.addBucketListItem("Visit Japan"))
        .willReturn(new BucketListItem(1, "Visit Japan", false, LocalDate.of(2026, 12, 22)));

    create(mockMvc)
        .post()
        .uri("/bucket-list")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"description\":\"Visit Japan\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.description")
        .isEqualTo("Visit Japan");
  }

  @Test
  void rejectsABlankDescription() {
    create(mockMvc)
        .post()
        .uri("/bucket-list")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"description\":\"\"}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void togglesAnItem() {
    given(toggleBucketListItem.toggleBucketListItem(1))
        .willReturn(new BucketListItem(1, "Visit Japan", true, LocalDate.of(2026, 12, 22)));

    create(mockMvc)
        .patch()
        .uri("/bucket-list/1/toggle")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.done")
        .isEqualTo(true);
  }
}
