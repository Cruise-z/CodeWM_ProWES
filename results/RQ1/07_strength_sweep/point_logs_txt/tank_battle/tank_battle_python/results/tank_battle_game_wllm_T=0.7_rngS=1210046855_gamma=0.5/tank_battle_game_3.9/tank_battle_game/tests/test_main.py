"""
Protocol-level test for the tank battle game.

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
    """Test that the Tank class can move correctly."""
    tank = Tank(initial_position=(10.0, 10.0))
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move((5.0, 5.0))
    new_pos = tank.get_position()
    
    assert new_pos == (15.0, 15.0)
    assert initial_pos == (10.0, 10.0)


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(initial_position=(20.0, 20.0))
    projectile_pos = tank.fire()
    
    assert projectile_pos == (20.0, 20.0)


def test_tank_destruction():
    """Test that the Tank class can be destroyed."""
    tank = Tank(max_health=50)
    tank.take_damage(50)
    
    assert tank.is_destroyed() is True


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(
        initial_position=(0.0, 0.0),
        initial_velocity=(1.0, 1.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Move the projectile
    projectile.move()
    new_pos = projectile.get_position()
    
    assert new_pos == (1.0, 1.0)


def test_projectile_interaction():
    """Test that the Projectile class can interact with a Tank."""
    tank = Tank(initial_position=(10.0, 10.0))
    projectile = Projectile(
        initial_position=(15.0, 10.0),  # Close enough to trigger interaction
        initial_velocity=(0.0, 0.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Interact with the tank
    result = projectile.interact(tank)
    
    # Should have interacted and damaged the tank
    assert result is True
    assert tank.get_health() == 75  # 100 - 25 = 75


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank(initial_position=(10.0, 10.0))
    projectile = Projectile(
        initial_position=(15.0, 10.0),  # Close enough to trigger collision
        initial_velocity=(0.0, 0.0)
    )
    
    collision = Collision()
    
    # Check if collision is detected
    result = collision.detect_tank_projectile_collision(tank, projectile)
    
    # Should detect collision due to proximity
    assert result is True


def test_game_state_update():
    """Test that the State class can update the game state."""
    tank = Tank(initial_position=(10.0, 10.0))
    projectile = Projectile(
        initial_position=(10.0, 10.0),
        initial_velocity=(0.0, 0.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    collision = Collision()
    state = State()
    
    # Update the game state
    state.update(tank, projectile, collision)
    
    # Game should not be over yet since tank is not destroyed
    assert state.is_game_over() is False


def test_game_over_condition():
    """Test that the game properly detects when it's over."""
    tank = Tank(max_health=50)
    projectile = Projectile(
        initial_position=(10.0, 10.0),
        initial_velocity=(0.0, 0.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Damage the tank to destroy it
    tank.take_damage(50)
    
    collision = Collision()
    state = State()
    
    # Update the game state
    state.update(tank, projectile, collision)
    
    # Game should be over and opponent should be winner
    assert state.is_game_over() is True
    assert state.get_winner() == "Opponent"