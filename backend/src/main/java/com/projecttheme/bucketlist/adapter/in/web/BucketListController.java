package com.projecttheme.bucketlist.adapter.in.web;

import com.projecttheme.bucketlist.application.port.in.AddBucketListItem;
import com.projecttheme.bucketlist.application.port.in.GetBucketList;
import com.projecttheme.bucketlist.application.port.in.ToggleBucketListItem;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/bucket-list", produces = MediaType.APPLICATION_JSON_VALUE)
public class BucketListController {

  private final GetBucketList getBucketList;
  private final AddBucketListItem addBucketListItem;
  private final ToggleBucketListItem toggleBucketListItem;

  public BucketListController(
      GetBucketList getBucketList,
      AddBucketListItem addBucketListItem,
      ToggleBucketListItem toggleBucketListItem) {
    this.getBucketList = getBucketList;
    this.addBucketListItem = addBucketListItem;
    this.toggleBucketListItem = toggleBucketListItem;
  }

  @GetMapping
  public List<BucketListItemResponse> listItems() {
    return getBucketList.getBucketList().stream().map(BucketListItemResponse::from).toList();
  }

  @PostMapping
  public BucketListItemResponse addItem(@Valid @RequestBody AddBucketListItemRequest request) {
    return BucketListItemResponse.from(addBucketListItem.addBucketListItem(request.description()));
  }

  @PatchMapping("/{id}/toggle")
  public BucketListItemResponse toggleItem(@PathVariable long id) {
    return BucketListItemResponse.from(toggleBucketListItem.toggleBucketListItem(id));
  }
}
