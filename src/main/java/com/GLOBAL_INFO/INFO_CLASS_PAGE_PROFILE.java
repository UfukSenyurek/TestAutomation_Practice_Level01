package com.GLOBAL_INFO;
import com.GLOBAL_ENUM.ENUM_Identification_Method ;
import com.GLOBAL_ENUM.ENUM_Check_Condition;

import java.util.ArrayList;
import java.util.List;


public class INFO_CLASS_PAGE_PROFILE {

    /* a public, instance‑level field – every object can
       have its own URL and your test scripts can read/write it. */
    public String URL;

    /** Ordered list of element identification pairs. */
    public List<PageIdentifier> PageIdentifiers = new ArrayList<>();


    public Page_search_Pair GetCorrectPair(String Identifier_Type) {


        return (Page_search_Pair) PageIdentifiers.get(0).Search_Pair;
    }

    public static class PageIdentifier {

        public final String Identifier_Type ;
        public final ENUM_Check_Condition Check_Condition;
        public List<Page_search_Pair> Search_Pair = new ArrayList<>(); ;

        public PageIdentifier(String Identifier_Type,ENUM_Check_Condition Check_Condition ) {
            this.Identifier_Type = Identifier_Type ;
            this.Check_Condition = Check_Condition;
            this.Search_Pair = Search_Pair;
        }

    }

    public static class Page_search_Pair {
        public final ENUM_Identification_Method method;
        public final String searchKey;

        public Page_search_Pair(ENUM_Identification_Method method, String searchKey) {
            this.method = method;
            this.searchKey = searchKey;
        }
    }


    /* the constructor prints the banner once per object. */
    public INFO_CLASS_PAGE_PROFILE() {
        System.out.println("---  GLOBAL info is avaliable ---\n====================================\n");
    }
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