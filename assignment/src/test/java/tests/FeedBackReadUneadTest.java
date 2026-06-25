package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.BusinessDetailsPage;
import pages.ExperienceRatingPage;
import pages.FeedbackCategoryPage;
import pages.LogoutPage;
import pages.ReadUnreadFeedbackPage;
import pages.ReviewFeedbackPage;
import pages.RewardLoginPage;
import pages.SearchBusinessPage;
import pages.SwitchToCustomerPage;
import testdata.SearchTestData;
import utils.NextButton;

public class FeedBackReadUneadTest extends BaseClass {
    
    @Test

public void FeedbackReadandUnReadValidation()throws Exception{
 
    NextButton nextButton = new NextButton(driver);
    RewardLoginPage reward =new RewardLoginPage(driver);

    SearchBusinessPage search = new SearchBusinessPage(driver);
     search.clickLoginBtn();
     reward.selectCountryCode("+91");
     reward.enterValidMobile();
     reward.clickContinue();
     reward.enterMasterOTP();
     reward.clickOtpContinue();
     System.out.println("OTP Entered");
     
     SwitchToCustomerPage customer  =new SwitchToCustomerPage(driver);
     customer.profileButton();
     customer.switchCustomerExperience();

     String input = SearchTestData.getRandomInput();
     search.handlePopup();

     search.searchAndClickFirst(input);
     System.out.println("firstelement clicked");

     BusinessDetailsPage businessDetails = new BusinessDetailsPage(driver);
     System.out.println("Business Name: " + businessDetails.getBusinessName());
     System.out.println("Business Address: " + businessDetails.getBusinessAddress());

     boolean isPresent = businessDetails.isTwocentsRewardsPresent();
     System.out.println("Twocents Rewards Present: " + isPresent);
     businessDetails.clickLetsDoIt();

     ExperienceRatingPage ratingPage = new ExperienceRatingPage(driver);
     ratingPage.dragAndCaptureFlow();
     ratingPage.printAndSelectRandom();
     nextButton.clickNext();
    

     FeedbackCategoryPage feedback = new FeedbackCategoryPage(driver);
     feedback.selectRandomCategory();
     nextButton.clickNext();
     feedback.enterFeedback();
     nextButton.clickNext();

     ReviewFeedbackPage reviewPage = new ReviewFeedbackPage(driver);
     reviewPage.clickEdit();
     reviewPage.editFeedback();
     reviewPage.selectAnonymous(true);
     nextButton.clickNext();
     reviewPage.sumbitButton();
     System.out.println("submited");


    boolean boom = reward.isBoomDisplayed();
     System.out.println("Boom status: " + boom);
     Assert.assertTrue(boom, "Boom is not displayed");
     System.out.println("Points : "+ reward.getRewardPoints());
     System.out.println(reward.getRewardText());
     reward.clickRewardContinue();
     System.out.println("Continue clicked");

     if(reward.isStreakPageDisplayed()) {
     System.out.println("Streak Text : " + reward.getStreakText());
     System.out.println("Highlighted Week : " + reward.getHighlightedWeek());
     }
     else {

    System.out.println("Streak page not displayed");
     }
    
    LogoutPage logout =new LogoutPage(driver);
    logout.profileIcon();
    System.out.println("Profileicon Clicked");

    ReadUnreadFeedbackPage  read =new ReadUnreadFeedbackPage(driver);
    read.clickFeedbackbtn();
    System.out.println("Feedbackoption Clicked");
    read.unReadFeedbacks();
    read.readFeedbacks();

  
  }
}








     









    
