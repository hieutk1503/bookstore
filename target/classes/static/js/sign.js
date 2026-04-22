const signInBtn = document.getElementById("sign-in-btn");
const signUpBtn = document.getElementById("sign-up-btn");
const container = document.querySelector(".container");

if (signUpBtn && container) {
  signUpBtn.addEventListener("click", () => {
    container.classList.add("sign-up-mode");
  });
}

if (signInBtn && container) {
  signInBtn.addEventListener("click", () => {
    container.classList.remove("sign-up-mode");
  });
}
