# Accessibility checklist

Use this checklist when reviewing the page:

- [x] The document declares its language (`lang="en"`) and includes a responsive viewport.
- [x] Semantic landmarks are used: `header`, `nav`, `main`, `section`, `article`, and `footer`.
- [x] Headings follow a meaningful hierarchy (`h1`, `h2`, `h3`).
- [x] Every form control has a visible, programmatically associated `<label>`.
- [x] Related radio buttons are grouped with `<fieldset>` and `<legend>`.
- [x] Required fields use the native `required` attribute and suitable input types.
- [x] Navigation links have descriptive text and a labelled navigation landmark.
- [x] Decorative artwork is hidden from assistive technology; the avatar has alternative text.
- [x] Keyboard focus is visible with `:focus-visible` styling.
- [x] Text and controls have clear contrast and touch-friendly sizing.
- [ ] Manually test keyboard-only navigation and a screen reader before production use.
- [ ] Verify colour contrast with an accessibility checker; visual review is not a substitute.
