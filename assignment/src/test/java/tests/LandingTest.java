package tests;


import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.BusinessDetailsPage;
import pages.ExperienceRatingPage;
import pages.FeedbackCategoryPage;
import pages.LandingPage;
import pages.LogoutPage;
import pages.ReviewFeedbackPage;
import pages.RewardLoginPage;
import utils.NextButton;

public class LandingTest extends BaseClass {

    @Test

    public void verifyRandomBusinessSelectionFlow() throws Exception {
    
     NextButton nextButton = new NextButton(driver);


     LandingPage landingPage = new LandingPage(driver);
     landingPage.clickShowMoreOnce();
     landingPage.clickRandomBusiness();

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

     RewardLoginPage reward =new RewardLoginPage(driver);
     reward.selectCountryCode("+91");
     reward.enterInvalidMobile();
     reward.clickContinue();
     System.out.println(reward.getErrorMessage());
     reward.enterValidMobile();
     reward.clickContinue();
     reward.enterMasterOTP();
     reward.clickOtpContinue();
     System.out.println("OTP Entered");
     boolean boom = reward.isBoomDisplayed();
     System.out.println("Boom status: " + boom);
     Assert.assertTrue(boom, "Boom is not displayed");
     System.out.println("Points : "+ reward.getRewardPoints());
     System.out.println(reward.getRewardText());
     reward.clickRewardContinue();
     System.out.println("Continue clicked");

     LogoutPage logout = new LogoutPage(driver);
      
     if(reward.isStreakPageDisplayed()) {
     System.out.println("Streak Text : " + reward.getStreakText());
     System.out.println("Highlighted Week : " + reward.getHighlightedWeek());
     }
     else {

    System.out.println("Streak page not displayed");
    logout.profileIcon();
    System.out.println("Profile icon is clicked");
    logout.logout();
    System.out.println("Logout Done");


  }
  }
}




