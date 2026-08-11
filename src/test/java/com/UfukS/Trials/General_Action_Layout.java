package com.UfukS.Trials;

public class General_Action_Layout {


    //STEP01// Set up a new webDriver for test case use
    /* This entails
    Declare Browser optíons and setup for use
    Declare webDriver with browser options
     */

    //STEP02// Set up string values for later form filling action
    /* This entails
    Declare Browser optíons and setup for use
    Declare webDriver with browser options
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
        Calling the url address
        Confirming the page is downloaded and displayed
        (confirmation requesres URL specific Xpath statement)
        Printing console info text for stage completion

     */


    //----------------------------------------------------------------------------------
    // Propositions for Global methods
    /* Note for AI Give me comment for all propositions separately add insights and warnings if there are obvious
       logical errors or downsides to the idea

     Proposition 1: (CHECK_PAGE_STATE)
     A Global method that will accept some parameters to check currently displayed pages url/and Xpaths

     Proposition 2:  (CHECK_PAGE_INSTALLING)
     A Global class for give wait to the browser after any type of new page installing resulting action, it will accept
     parameters for waiting conditions
     Will check for any generic disruptions from the browser such as permission asking or warnings for unsafe websites
     or capthca's etc.

     Proposition 3:  (CHECK_UNWANTED_ELEMENTS)
     A Global class for checking if an extra tab opened or an 'add popup blocking the interaction of the webpage' opened
     onto the page etc.

     Proposition 4: (DO_ACTION_CLICK)
     A Global class to the do a click action on a given Xpath info and check intended result
     It should use 'CHECK_PAGE_INSTALLATION' and 'CHECK_PAGE_STATE' method in itself for confirming of
     click actions results
     note: it should selectively do so the use-cases of CHECK methods should be optional by parameters
     Example: if the click action is intended to create a page it should use
     'CHECK_PAGE_INSTALLING' and 'CHECK_PAGE_STATE' but if it's not a button for opening a new page it should only use
     'CHECK_PAGE_STATE' the 'CHECK_UNWANTED_ELEMENTS' methods use should be optional as well

     Proposition 5: (DO_ACTION_GOTO_URL)
     A Global class for installing a page directly will accept a page info for the installing command
     It will employ CHECK_PAGE_INSTALLING and CHECK_PAGE_STATE methods the CHECK_UNWANTED_ELEMENTS methods use
     will be optional

     Proposition 6:
     All global methods can accept a string value for printing onto the console after whole methods
     completes succesfully also in the uses INFO-CLASSes for confirmation of states the info classs could hold a
     string value that has a declaration of what they are the confirmation for this string could also can be printed

    */

    // Propositions for Info Class Use as parameters in the global methods
    /* Note for AI Give me comment for all propositions separately add insights and warnings if there are
       obvious logical errors or downsides to the idea

     Proposition 1: (PAGE-PROFILE-INFO-CLASS)
     I think since all new page loading actions either be direct installation commands by the code or result of a button
     click action etc. it is required to check if the installed new page is the one intended and if its
     correctly displayed Hence I think a generalized method for current page confirmation is in order, and it should
     accept a PAGE-PROFILE-INFO-CLASS parameter This PAGE-PROFILE-INFO-CLASS must have the desired url and the
     Xpath info for confirmation purposes If the PAGE-PROFILE-INFO-CLASS doesn't have a url info it only should check
     the xPAth statements the xPaths should be any number of list of elements each list should have option `ALL/ANY` to
     declare if the list elements all should be checked to return true or any of them to be true is enough

    Proposition 2: (LOCAL_CASE_STATE)
    An info class that will hold the current desired pages info class and the in use webDriver info etc.
    (it can have a builder and destroyer for the webdriver)


    */
    // Note for AI Give me overall insights and warnings if there are obvious logical errors or downsides to the idea

}
