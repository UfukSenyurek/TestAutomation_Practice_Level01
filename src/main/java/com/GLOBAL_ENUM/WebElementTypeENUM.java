package com.GLOBAL_ENUM;

public enum WebElementTypeENUM {
    CLICKABLE_SelectOnly,// click action only causes selecting - CANT use .clear()
    CLICKABLE_CheckBox,// click action can be use to select and unselect
    FIELD_Mutable,//.sendKeys() this does add to the current field - .clear() clears the field
    FIELD_unMutable, // - CANT use .clear() - CANT use .sendkeys()
    DROPDOWN_LIST//

    // NOTE with fields if its nott read able it still allows to use ".getText()" but it won't return a thing
}
