package com.example.demo.controller;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Review;
import com.example.demo.form.ReviewSearchForm;

@Controller
public class ReviewListController {
  // 検索リクエスト, フォームにはレビューサーチフォームのフィールド
  @PostMapping("/search-review")
  private String searchReview(@ModelAttribute ReviewSearchForm form, Model model) {

    List<Review> list = new ArrayList<Review>();  // ジェネリクスがレビューのリストを作成
    // テストデータ1, エンティティレビューの5項目をセッターで設定 
    Review review = new Review();
    review.setReviewId(1);
    review.setRestaurantId(1);
    review.setUserId("user1");
    review.setVisitDate(Date.valueOf("2027-07-01"));
    review.setRating(3);
    review.setComment("comment1");
    // 配列に追加
    list.add(review);

// テストデータ2
		review = new Review();
		review.setReviewId(2);
		review.setRestaurantId(1);
		review.setUserId("user2");
		review.setVisitDate(Date.valueOf("2027-07-02"));
		review.setRating(4);
		review.setComment("comment2");
		list.add(review);
// テストデータここまで

// 結果が0件より大きい場合はmodelにデータを格納,size()メソッドは、ArrayListやHashMap、HashSetなどのコレクションに入っている要素数を int 型で取得するため
    if(list.size() > 0) {
      // 属性名はレビューリスト、データはテストデータアレイリストを渡す
      model.addAttribute("reviewList", list);
    }

    return "review-list";
  }
}
