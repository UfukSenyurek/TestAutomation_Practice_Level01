package com.GLOBAL_INFO;

import com.GLOBAL_ENUM.WebElementTypeENUM;
import com.GLOBAL_ENUM.LocatorTypeENUM;

import java.util.ArrayList;
import java.util.List;

public class INFO_CLASS_FORM { //TO-DO THIS SCHEMA TAKING SHOULDN'T GIVE ACTUAL DATA BUT for now it will be like that

    String theNameOfTheFrom;
    List<INFO_CLASS_FIELD> FormFieldElements = new ArrayList<>();

    public INFO_CLASS_FORM (String FormSCHEMACODE )
    {
         if (FormSCHEMACODE == "LOGINpage_LogIn_SCHEMA")
         {
             this.FormFieldElements = new LOGINpage_LogIn_SCHEMA_DATAEXAMPLE ().FormFieldElements;
         }
         else if (FormSCHEMACODE == "LOGINpage_SignUp_SCHEMA") {
             this.FormFieldElements = new LOGINpage_SignUp_SCHEMA_DATAEXAMPLE ().FormFieldElements;
         }
         else if (FormSCHEMACODE == "SIGNUPpage_CreateAccount_SCHEMA") {
             this.FormFieldElements = new SIGNUPpage_CreateAccount_SCHEMA_DATAEXAMPLE ().FormFieldElements;

         }
    }





    //---------------------------------------------------------------------------------------------------------------------------

    public class LOGINpage_LogIn_SCHEMA_DATAEXAMPLE
    {
        List<INFO_CLASS_FIELD> FormFieldElements = new ArrayList<>();

        public void LOGINpage_LogIn_SCHEMA_DATAEXAMPLE()
        {
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","emailAddress",
                    LocatorTypeENUM.XPATH,  "keyPath", WebElementTypeENUM.FIELD, "xx"));
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","passWord",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD, "xx"));
        }


    }
    public class LOGINpage_SignUp_SCHEMA_DATAEXAMPLE
    {
        List<INFO_CLASS_FIELD> FormFieldElements = new ArrayList<>();

        public void LOGINpage_SignUp_SCHEMA_DATAEXAMPLE()
        {
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","name",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "xx"));
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","emailAddress",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "xx"));
        }

// TEST CASES divided by their component steps to asure re-usability and shared process-flow for better maintainability

    }
    public class SIGNUPpage_CreateAccount_SCHEMA_DATAEXAMPLE
    {
        List<INFO_CLASS_FIELD> FormFieldElements = new ArrayList<>();

        public void SIGNUPpage_CreateAccount_SCHEMA_DATAEXAMPLE()
        {
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","UserCredential_Title",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "MALE"));
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","name",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "xx"));
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","emailAddress",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "xxx"));
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","passWord",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "xx"));
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","dateOfBirth",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "xx"));
            FormFieldElements.add(new INFO_CLASS_FIELD("fieldRefCode","url","dateOfBirth",
                    LocatorTypeENUM.XPATH, "keyPath", WebElementTypeENUM.FIELD,  "xx"));
            // TO-DO form date will be added
        }


    }







}
/*
Proposition 3: (INFO_CLASS_FORM)
An info class that will hold a  list that has paired elements (string xPath,string info,bool isAdditive = false)
The first string will be a xpath to determine the specific field on the page
Second string will be the string that will be used to fill the field with.
third bool will be a set to false by default

 */
