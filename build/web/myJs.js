function frmValidate(frm)
{
  if(frm.Name.value.trim()=="")
  {
   alert("Enter Product Name : ");
   frm.Name.focus();
   return false;
  }
  
  if(frm.Price.value.trim()=="")
  {
   alert("Enter Price");
   frm.Price.focus();
   return false;
  }
  
  if(frm.Quantity.value.trim()=="")
  {
   alert("Enter Quantity");
   frm.Quantity.focus();
   return false;
  }
  
  if(frm.Date.value.trim()=="")
  {
   alert("Enter Date");
   frm.Date.focus();
   return false;
  }
  if(isNaN(frm.Price.value))  {
   alert("Enter Numeric Value");
   frm.Price.focus();
   return false;
  }
  if(isNaN(frm.Quantity.value))  {
   alert("Enter Numeric Value");
   frm.Quantity.focus();
   return false;
  }
  return true;
 }
function isNum(evt)
{
  var charCode = (evt.which) ? evt.which : event.keyCode
  if(charCode==46)  {
    return true;
  }   
  else if(! (charCode >= 48 &&charCode <= 57))  {
   return false;
  }    
  return true;
}
 
function doDisplay() {
 document.forms[0].action="CRUD.bsr?action=display";
 document.forms[0].submit();
 }

function doSearch(){
 document.forms[0].action="dispRec.jsp";
 document.forms[0].submit();
 }
function doHome(){
 document.forms[0].action="index.jsp";
 document.forms[0].submit();
 }
function doConfirmDel(){
 if(confirm("Are you sure...?You want to delete this record...?"))
 {
  return(true);
 }
 else {
  return(false);
 }
}