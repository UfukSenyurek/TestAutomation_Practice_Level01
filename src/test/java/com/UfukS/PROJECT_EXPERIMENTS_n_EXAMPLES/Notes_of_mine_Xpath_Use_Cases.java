package com.UfukS.PROJECT_EXPERIMENTS_n_EXAMPLES;

public class Notes_of_mine_Xpath_Use_Cases {




/*


Bilmeniz gereken komutlar
Komut Amaç
mvn clean Önceki derleme çıktısını temizler.
mvn test Testleri çalıştırır.
mvn clean test Temiz ortamda testleri çalıştırır.
mvn dependency:tree Bağımlılık ağacını gösterir.

------------------------------------------------------------


Downward/descendant  search:


blabla//??
blabla/descendant::a[x]
blabla//a[contains(text(),'Home')]
(	`Home` being a no class stray string )

blabla//a[@classname='nav navbar-nav']

this allows for an indefinite level of Downward/descendant  search starting from currently declared standpoint
 (`a` being the sub level_element type cornered brackets `[`,`]` for specifying a filtering for any fitting `a` type element with further conditions)

( `@classname=`anyValue` is for getting a leve_elements `class` type members value having state for example in the case of ?
`<a href="/" style="color: orange;">
	<i class="fa fa-home"></i>
	Home
 </a>` )

blabla/??
on the contrary this only checks its immediate children properties

------------------------------------------------------------

Upward/ancestor/parent  search:


blabla/ancestor::div[1]
upper boundless search and the first `div` labeled level_element OR the first elements of parallel route node elements upper search results (at no nested search a deduction is getting applied this stuff is like multiverse haha)

blabla/ancestor::div[last()]
upper boundless search and the last `div` labeled level_element OR first elements of parallel going searches

blabla/ancestor::*[1]
blabla/parent::*
don't care label (the parent/first ancestor) element

blabla/ancestor::*
all the levels of ancestors of the search starting node (this stuff won't select a single incarnation this type of search will make the process multiple its threads very VERY much more )


blabla//ancestor::*[last()]
this is the uppermost element of its all


(//*[contains(text(),'H')]/parent::*)[1]
(blablaSome thing that is really messy like multithreaded inconsolably widened)[1]
this warping with () and [1] makes it select the very first element to cut it down to single node

*/
   // ------------------------------------------------------------
    // preceding/following/sibling  search:

//ul[@class='nav navbar-nav']//a[contains(text(),' Products')]/parent::*/preceding-sibling::*[1]/following-sibling::*[2]/preceding-sibling::*[2]
    /*

    blabla/preceding-sibling::*[x]
    this means same level siblings go x times former sibling element  IF THERE IS enough siblings present from the selected node  NO CYCLING !!

    blabla/following-sibling::*[x]
    this means same level siblings go x times next sibling element IF THERE IS enough siblings present from the selected node  NO CYCLING !!

    ATTENTION !! the `/preceding::*`  or `/following::*` could be used as such but the results are not consistent and VERY PROBLEMATIC so don't do it

    */
/*

SPECIAL STUFF

        THE [xxxx] can be used like [1] (giving an specified element if the result is list)
        or like :
        [name()='div']  (the element been searched has `div` as its level_element name THIS IS GOOD because it searches for a type not a value )
        [starts-with(@id,'step')] find the values that starts with `step` e.g. `stepasdasdasd`
        [contains(@class,'error')]
        [last()]
        [@id='content'] this is same as [@classname='content']
        [contains(text(),'Home')] the not calss variable string could be located by this




*/

    /*
    .sendKeys() this does add to the current field

       CLICKABLE_SelectOnly,// click action only causes selecting - CANT use .clear()
    CLICKABLE_AbleToUnSelect,// click action can be use to select and unselect
    FIELD_Mutable,//.sendKeys() this does add to the current field - .clear() clears the field
    FIELD_unMutable, // - CANT use .clear() - CANT use .sendkeys()
    DROPLIST//



    */


}
