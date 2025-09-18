
public class Action {
	private ActionType actionType;
	private double damage;
	private double effectPercent;
	private CharacterSprite owner;
	private CharacterSprite target;
	private int turnPenalty;
	
	public Action(ActionType actionType, double damage, double effectPercent, CharacterSprite owner, CharacterSprite target, int turnPenalty) {
		this.actionType = actionType;
		this.damage = damage;
		this.effectPercent = effectPercent;
		this.target = target;
		this.owner = owner;
		
		this.turnPenalty = turnPenalty; //negative means it will have lower priority (Will be closer to end in turnOrder), vice-versa
	}
	public void setOwner(CharacterSprite owner) {
		this.owner = owner;
	}
	public CharacterSprite getOwner() {
		return owner;
	}
	public void setTarget(CharacterSprite target) {
		this.target = target;
	}
	public CharacterSprite getTarget() {
		return target;
	}
	public ActionType getActionType() {
		return actionType;
	}
	
	public void setDamage(double damage) {
		this.damage = damage;
	}
	
	public double getDamage() {
		return damage;
	}
	
	public double getEffectPercent() {
		return effectPercent;
	}
	
	public int getTurnPenalty() {
		return turnPenalty;
	}
}
