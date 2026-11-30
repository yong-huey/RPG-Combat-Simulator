package com.rpgsim.skill;

import com.rpgsim.model.Character;
import com.rpgsim.enums.TargetType;

public abstract class AbstractSkill implements Skill{
    private final String name;
    private final int manaCost;
    private final TargetType targetType;

    private boolean isValidTarget(Character caster, Character target){
        switch(getTargetType()){
            case SELF: return caster == target;
            case ENEMY: return caster != target;
            case ALLY: return false;
            case SELF_OR_ALLY: return caster == target;
            case ANY: return true;
            default: return false;
        }
    }

    protected AbstractSkill(String name, int manaCost, TargetType targetType){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Skill name cannot be null or blank.");
        }
        if (manaCost < 0){
            throw new IllegalArgumentException("Mana cost cannot be negative.");
        }
        if(targetType == null){
            throw new IllegalArgumentException("Target type cannot be null.");
        }

        this.name = name;
        this.manaCost = manaCost;
        this.targetType = targetType;
    }

    @Override
    public String getName(){
        return name;
    }

    @Override 
    public int getManaCost(){
        return manaCost;
    }

    @Override 
    public final TargetType getTargetType(){
        return targetType;
    }

    protected SkillResult validateExecution(Character caster, Character target){
        if(caster == null){
            return new SkillResult(false, "Caster cannot be null.");
        }
        if(target == null){
            return new SkillResult(false, "Target cannot be null.");
        }
        if(!isValidTarget(caster, target)){
            return new SkillResult(false, "Invalid target for " + getName() + ".");
        }
        if(!caster.isAlive()){
            return new SkillResult(false, caster.getName() + " is defeated and cannot use skills.");
        }
        if(!target.isAlive()){
            return new SkillResult(false, target.getName() + " is already defeated.");
        }
        if(!caster.hasEnoughMana(getManaCost())){
            return new SkillResult(false, caster.getName() + " has insufficient mana.");
        }
        return new SkillResult(true, "Skill execution validated successfully.");
    }
}
