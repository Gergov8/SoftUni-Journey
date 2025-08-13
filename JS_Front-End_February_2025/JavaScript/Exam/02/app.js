function solve() {
    const firstNameInput = document.getElementById("first_name");
    const lastNameInput = document.getElementById("last_name");
    const phoneInput = document.getElementById("phone");
    const addBtn = document.getElementById("add_btn");
    const pendingList = document.getElementById("pending_contact_list");
    const contactList = document.getElementById("contact_list");
  
    addBtn.addEventListener("click", function (e) {
      e.preventDefault();
  
      const firstName = firstNameInput.value.trim();
      const lastName = lastNameInput.value.trim();
      const phone = phoneInput.value.trim();
  
      if (!firstName || !lastName || !phone) {
        return;
      }
  
      const li = document.createElement("li");
      li.className = "contact";
  
      const nameSpan = document.createElement("span");
      nameSpan.className = "names";
      nameSpan.textContent = `${firstName} ${lastName}`;
  
      const phoneSpan = document.createElement("span");
      phoneSpan.className = "phone_number";
      phoneSpan.textContent = phone;
  
      const editBtn = document.createElement("button");
      editBtn.className = "edit_btn";
      editBtn.textContent = "Edit";
      editBtn.addEventListener("click", () => {
        firstNameInput.value = firstName;
        lastNameInput.value = lastName;
        phoneInput.value = phone;
        pendingList.removeChild(li);
      });
  
      const verifyBtn = document.createElement("button");
      verifyBtn.className = "verify_btn";
      verifyBtn.textContent = "Verify";
      verifyBtn.addEventListener("click", () => {
        const verifiedLi = document.createElement("li");
        verifiedLi.className = "verified_contact";
  
        const verifiedNameSpan = document.createElement("span");
        verifiedNameSpan.className = "names";
        verifiedNameSpan.textContent = nameSpan.textContent;
  
        const verifiedPhoneSpan = document.createElement("span");
        verifiedPhoneSpan.className = "phone_number";
        verifiedPhoneSpan.textContent = phoneSpan.textContent;
  
        const deleteBtn = document.createElement("button");
        deleteBtn.className = "delete_btn";
        deleteBtn.textContent = "Delete";
        deleteBtn.addEventListener("click", () => {
          contactList.removeChild(verifiedLi);
        });
  
        verifiedLi.appendChild(verifiedNameSpan);
        verifiedLi.appendChild(verifiedPhoneSpan);
        verifiedLi.appendChild(deleteBtn);
        contactList.appendChild(verifiedLi);
  
        pendingList.removeChild(li);
      });
  
      li.appendChild(nameSpan);
      li.appendChild(phoneSpan);
      li.appendChild(editBtn);
      li.appendChild(verifyBtn);
      pendingList.appendChild(li);
  
      firstNameInput.value = "";
      lastNameInput.value = "";
      phoneInput.value = "";
    });
  }
  
  module.exports = solve;
  