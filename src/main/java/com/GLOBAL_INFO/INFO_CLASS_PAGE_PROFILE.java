package com.GLOBAL_INFO;

public class INFO_CLASS_PAGE_PROFILE {
}

   /* Note for AI Give me comment for all propositions separately add insights and warnings if there are
       obvious logical errors or downsides to the idea

     Proposition 1: (INFO_CLASS_PAGE_PROFILE)
     I think since all new page loading actions either be direct installation commands by the code or result of a button
     click action etc. it is required to check if the loaded new page is the one intended and if its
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


    */