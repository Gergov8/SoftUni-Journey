function solve(input) {
    const membersCount = Number(input.shift());
    const guild = {};
  
    // Populate the guild
    for (let i = 0; i < membersCount; i++) {
      const [name, role, skillStr] = input[i].split(" ");
      const skills = skillStr.split(",");
      guild[name] = {
        role,
        skills
      };
    }
  
    const results = [];
  
    for (let i = membersCount; i < input.length; i++) {
      const line = input[i];
      if (line === "End") break;
  
      const [command, name, param2, param3] = line.split(" / ");
  
      if (command === "Perform") {
        const role = param2;
        const skill = param3;
  
        if (guild[name].role === role && guild[name].skills.includes(skill)) {
          results.push(`${name} has successfully performed the skill: ${skill}!`);
        } else {
          results.push(`${name} cannot perform the skill: ${skill}.`);
        }
      }
  
      else if (command === "Reassign") {
        const newRole = param2;
        guild[name].role = newRole;
        results.push(`${name} has been reassigned to: ${newRole}`);
      }
  
      else if (command === "Learn Skill") {
        const newSkill = param2;
        if (guild[name].skills.includes(newSkill)) {
          results.push(`${name} already knows the skill: ${newSkill}.`);
        } else {
          guild[name].skills.push(newSkill);
          results.push(`${name} has learned a new skill: ${newSkill}.`);
        }
      }
    }
  
    // Final output of all guild members
    for (const name in guild) {
      const { role, skills } = guild[name];
      const sortedSkills = skills.slice().sort((a, b) => a.localeCompare(b));
      results.push(`Guild Member: ${name}, Role: ${role}, Skills: ${sortedSkills.join(", ")}`);
    }
  
    return results.join("\n");
  }
  

  solve([
    "3",
    "Arthur warrior swordsmanship,shield",
    "Merlin mage fireball,teleport",
    "Gwen healer healing,alchemy",
    "Perform / Arthur / warrior / swordsmanship",
    "Perform / Merlin / warrior / fireball",
    "Learn Skill / Gwen / purification",
    "Perform / Gwen / healer / purification",
    "Reassign / Merlin / healer",
    "Perform / Merlin / healer / teleport",
    "End"
  ]
  );