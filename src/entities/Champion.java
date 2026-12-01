package entities;

public class Champion {

	private String name;
	private int life;
	private int attack;
	private int armor;

	public Champion(String name, int life, int attack, int armor) {
		this.name = name;
		this.life = life;
		this.attack = attack;
		this.armor = armor;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getLife() {
		return life;
	}

	public int getAttack() {
		return attack;
	}

	public int getArmor() {
		return armor;
	}

	public void takeDamage(Champion other) {
		int damage = Math.max(1, other.getAttack() - armor);
		life = Math.max(0, life - damage);
	}

	public String status() {
		String text = name + ": " + life + " de vida";

		if (life == 0) {
			text += " (morreu)";
		}

		return text;
	}

}
