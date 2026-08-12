package com.UfukS.Trials;

public class General_Action_Layout {

    /*Note for AI: You are a Test automation professional of a big company the following STEPs is a
      blueprint of a test automation case's executer class following the steps there are Proposition items
      for how to create a global classes and methods for such test case classes answer study all the material
       give comments example code for the required code
    */

    //STEP01// Set up a new webDriver for test case use
    /* This entails
    Declare Browser optíons and setup for use
    Declare webDriver with browser options
     */

    //STEP02// Set up string values for later form filling action
    /* This entails
    Declare Test case specific information username password etc. for later use on forms and such
     */

    //STEP03// Open a webSite by direct command (THIS CAN BE A GLOBAL METHOD)
    /* This entails
        Calling the url address
        Giving appropriate waiting time to downloading
        --Check for possible distributions from the browser such as pop-ups asking for local device access
        permissions and such
        Confirming the page is installed and displayed
        (confirmation is URL specific Xpath statement)
        Printing console info text for stage completion

     */

    //STEP04// Click a button to open up a new page (THIS CAN BE A GLOBAL METHOD)
    /* This entails
        Clicking the button related to the Xpath strings set for this button
        Confirming the page is downloaded and displayed and also diffirently than other possible confirmation for the
        same page elements correct display check the case-STEP specific page properties are present on the page
        (confirmation requesres URL specific Xpath statement)
        Printing console info text for stage completion

     */

    //STEP05// Fíll a form on the webpage with the variables declared in the STEP02
    /* This entails
        Using webpage specific xPath values to select correct fields to fill with matching string variables and later
        check if the fields filled as intended
        Printing console info text for stage completion

     */

    //STEP06// Click a button to send the form and possibly that  causes a reaction (e.g. directing new page install)
    /* This entails
        Clicking the button related to the Xpath strings set for this button
        if the result is expected to be a new page to open:
        Confirming the page is downloaded and displayed and also diffirently than other possible confirmation for the
        same page elements correct display check the case-STEP specific page properties are present on the page
        (confirmation requesres URL specific Xpath statement)
        Printing console info text for stage completion
     */

    //STEP07// Click a button to open up a new page (THIS CAN BE A GLOBAL METHOD)
    /* This entails
        Clicking the button related to the Xpath strings set for this button
        Confirming the page is downloaded and displayed and also diffirently than other possible confirmation for the
        same page elements correct display check the case-STEP specific page properties are present on the page
        (confirmation requesres URL specific Xpath statement)
        Printing console info text for stage completion

     */



    //----------------------------------------------------------------------------------
    // Propositions for Global methods
    /* Note for AI Give me comment for all propositions separately add insights and warnings if there are obvious
       logical errors or downsides to the idea

     Proposition 1: (CHECK_STATE_PAGE)
     A Global method that will accept some parameters to check currently displayed pages url/and Xpaths

     Proposition 2:  (CHECK_INSTALLING_PAGE)
     A Global method for give wait to the browser after any type of new page installing resulting action, it will accept
     parameters for waiting conditions
     Will check for any generic disruptions from the browser such as permission asking or warnings for unsafe websites
     or capthca's etc.

     Proposition 3:  (CHECK_UNWANTED)
     A Global method for checking if an extra tab opened or an 'add popup blocking the interaction of the webpage' opened
     onto the page etc. Method will have option parameters for sub methods activation such as
     'CHECK_UNWANTED_TABS','CHECK_UNWANTED_POPUP','CHECK_UNWANTED_BLOCKING_TOPLAYER' etc.

     Proposition 4: (DO_ACTION_CLICK)
     A Global method to the do a click action on a given Xpath info and check intended result
     It should use 'CHECK_INSTALLING_PAGE' and 'CHECK_STATE_PAGE' method in itself for confirming of
     click actions results
     note: it should selectively do so the use-cases of CHECK methods should be optional by parameters
     Example: if the click action is intended to create a page it should use
     'CHECK_INSTALLING_PAGE' and 'CHECK_STATE_PAGE' but if it's not a button for opening a new page it should only use
     'CHECK_STATE_PAGE' the 'CHECK_UNWANTED' methods use should be optional as well

     Proposition 5: (DO_ACTION_GOTO_URL)
     A Global method for installing a page directly will accept a page info for the installing command
     It will employ CHECK_INSTALLING_PAGE and CHECK_STATE_PAGE methods the CHECK_UNWANTED methods use
     will be optional

     Proposition 6: (DO_ACTION_FILL_FIELD)
     A Global method will accept 3 parameters (string xPath,string fillingValue,bool isAdditive )
     The  method will first declare an empty local string 'fieldValue'
     Will get the current value from the page field using the xpath will save it to fieldValue
     Declare an empty local bool 'ResetField default is true, ' if the field were empty set 'ResetField' to false
     if the third bool parameter value 'isAdditive' =  false will set 'fieldValue' with the 'fillingValue'
     if the third bool parameter value 'isAdditive' =  true will add 'fillingValue' end to end of 'fieldValue' variable
     if the 'ResetField' = true reset the page field
     Method will sendkeys to the page field selected by the 'xPath' the 'fieldValue' will be used for filling
     Method will check the field to see if its eques to 'fieldValue' if not will throw an error

     Proposition 7: (DO_ACTION_FILL_FORM)
     A Global method will accept an info class parameter 'INFO_CLASS_FORM' that has a list  the method will
     use all of this list elements to call 'DO_ACTION_FILL_FIELD' in a for loop




     Proposition 8:
     All global methods especialy 'CHECK_STATE_PAGE' should accept a string value for printing onto the console after
     whole methods succesfully completes also in the uses INFO-CLASSes for confirmation of states the info classs could
     hold a string value that has a declaration of what they are the confirmation for this string
     could also can be printed

    */

    // Propositions for Info Class Use as parameters in the global methods
    /* Note for AI Give me comment for all propositions separately add insights and warnings if there are
       obvious logical errors or downsides to the idea

     Proposition 1: (INFO_CLASS_PAGE_PROFILE)
     I think since all new page loading actions either be direct installation commands by the code or result of a button
     click action etc. it is required to check if the installed new page is the one intended and if its
     correctly displayed Hence I think a generalized method for current page confirmation is in order, and it should
     accept a INFO_CLASS_PAGE_PROFILE parameter This INFO_CLASS_PAGE_PROFILE must have the desired url and the
     page_Confirmation_Xpath variable for confirmation purposes If the INFO-CLASS-PAGE-PROFILE doesn't have a url info
     it only should check the  page_Confirmation_Xpath variables they should be any number of list of elements each list
     should have option `ALL/ANY` to declare if the list elements all should be checked to return true
     or any of them to be true is enough to return 'true'.

     This class should have xPath addres string variables other than the pages core identity checking.
     Class should have a case_step_specific_xPath identifiers paired list in it
     Class should have a clickables_Xpath string list and a list for form INFO_CLASS_FORM elements
     (not copied only referenced) for further possible usage


    Proposition 2: (INFO_CLASS_CASE_STATE_LOCAL)
    An info class that will hold the current desired pages info class and the in use webDriver info etc.
    (it can have a builder and destroyer for the webdriver)

    Proposition 3: (INFO_CLASS_FORM)
    An info class that will hold a  list that has paired elements (string xPath,string info,bool isAdditive = false)
    The first string will be a xpath to determine the specific field on the page
    Second string will be the string that will be used to fill the field with.
    third bool will be a set to false by default


    */
    // Note for AI Give me overall insights and warnings if there are obvious logical errors or downsides to the idea

}
