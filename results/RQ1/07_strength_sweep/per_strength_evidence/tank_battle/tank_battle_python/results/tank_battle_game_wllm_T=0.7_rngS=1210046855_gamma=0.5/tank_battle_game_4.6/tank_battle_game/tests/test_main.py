"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_movement():
    """Test that Tank can move correctly."""
    tank = Tank(initial_position=(10.0, 10.0))
    initial_pos = tank.get_position()
    
    # Move tank
    tank.move((5.0, 5.0))
    new_pos = tank.get_position()
    
    assert new_pos == (15.0, 15.0)
    assert initial_pos != new_pos


def test_tank_firing():
    """Test that Tank can fire a projectile."""
    tank = Tank(initial_position=(20.0, 20.0))
    projectile_pos = tank.fire()
    
    assert projectile_pos == (20.0, 20.0)


def test_tank_destroyed():
    """Test that Tank correctly reports when it's destroyed."""
    tank = Tank(max_health=50)
    
    # Tank should not be destroyed initially
    assert not tank.is_destroyed()
    
    # Tank should be destroyed after taking enough damage
    tank.take_damage(100)
    assert tank.is_destroyed()


def test_projectile_movement():
    """Test that Projectile can move correctly."""
    projectile = Projectile(
        initial_position=(0.0, 0.0),
        initial_velocity=(1.0, 1.0)
    )
    
    # Activate projectile
    projectile.set_active(True)
    
    initial_pos = projectile.get_position()
    projectile.move()
    new_pos = projectile.get_position()
    
    assert new_pos == (1.0, 1.0)
    assert initial_pos != new_pos


def test_projectile_interaction():
    """Test that Projectile can interact with Tank correctly."""
    tank = Tank(initial_position=(10.0, 10.0), max_health=100)
    projectile = Projectile(
        initial_position=(15.0, 15.0),  # Within hit radius
        initial_velocity=(0.0, 0.0)
    )
    
    # Activate projectile
    projectile.set_active(True)
    
    # Interact - should cause damage
    result = projectile.interact(tank)
    
    assert result is True
    assert tank.get_health() == 75  # 100 - 25 = 75


def test_collision_detection():
    """Test that Collision can detect tank-projectile collisions."""
    tank = Tank(initial_position=(10.0, 10.0), max_health=100)
    projectile = Projectile(
        initial_position=(15.0, 15.0),  # Within hit radius
        initial_velocity=(0.0, 0.0)
    )
    
    # Activate projectile
    projectile.set_active(True)
    
    collision = Collision()
    collision_result = collision.detect_tank_projectile_collision(tank, projectile)
    
    assert collision_result is True


def test_game_state_update():
    """Test that State can update tank state correctly."""
    tank = Tank(initial_position=(0.0, 0.0))
    state = State()
    
    # Update tank state
    state.update_tank_state(tank, (5.0, 5.0))
    new_pos = tank.get_position()
    
    assert new_pos == (5.0, 5.0)


def test_game_over_check():
    """Test that State correctly identifies when the game is over."""
    tank1 = Tank(max_health=50)
    tank2 = Tank(max_health=50)
    
    state = State()
    
    # Game should not be over initially
    assert not state.check_game_over(tank1, tank2)
    
    # Game should be over when one tank is destroyed
    tank1.take_damage(100)
    assert state.check_game_over(tank1, tank2)


def test_winner_detection():
    """Test that State correctly determines the winner."""
    tank1 = Tank(max_health=50)
    tank2 = Tank(max_health=50)
    
    state = State()
    
    # No winner initially
    assert state.get_winner(tank1, tank2) is None
    
    # Tank1 destroyed, Tank2 wins
    tank1.take_damage(100)
    assert state.get_winner(tank1, tank2) == "Player 2"
    
    # Reset tanks
    tank1 = Tank(max_health=50)
    tank2 = Tank(max_health=50)
    
    # Tank2 destroyed, Tank1 wins
    tank2.take_damage(100)
    assert state.get_winner(tank1, tank2) == "Player 1"