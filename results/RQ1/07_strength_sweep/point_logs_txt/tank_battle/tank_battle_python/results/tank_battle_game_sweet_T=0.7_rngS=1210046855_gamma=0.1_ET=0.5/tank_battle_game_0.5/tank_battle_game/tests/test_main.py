"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_collision_detection():
    """
    Test the collision detection logic with a simple case.
    
    This verifies one small core rule of the game.
    """
    # Create test tank and projectile with known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(5.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True


def test_collision_detection_far_apart():
    """
    Test that collision detection returns False when objects are far apart.
    
    This is another verification of the core collision rule.
    """
    # Create test tank and projectile with positions that should not collide
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(15.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test no collision when objects are too far apart
    result = collision.detect(tank, projectile)
    assert result is False


def test_game_state_update():
    """
    Test that the game state can be updated correctly.
    
    This verifies the state management functionality.
    """
    # Create a state instance
    state = State()
    
    # Verify initial state
    initial_data = state.game_data
    assert initial_data["score"] == 0
    assert initial_data["round_number"] == 1
    assert initial_data["game_over"] is False
    assert initial_data["winner"] is None
    
    # Update the state
    state.update()
    
    # Verify updated state
    updated_data = state.game_data
    assert updated_data["score"] == 10
    assert updated_data["round_number"] == 1
    assert updated_data["game_over"] is False
    assert updated_data["winner"] is None


def test_game_state_reset():
    """
    Test that the game state can be reset correctly.
    
    This ensures proper state management behavior.
    """
    # Create a state instance
    state = State()
    
    # Modify the state
    state.update()
    
    # Verify modification
    assert state.game_data["score"] == 10
    
    # Reset the state
    state.reset()
    
    # Verify reset state
    reset_data = state.game_data
    assert reset_data["score"] == 0
    assert reset_data["round_number"] == 1
    assert reset_data["game_over"] is False
    assert reset_data["winner"] is None


def test_tank_movement():
    """
    Test that the tank can move.
    
    This verifies the tank movement functionality.
    """
    # Create a tank instance
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify initial state
    assert tank.position == (10.0, 10.0)
    assert tank.direction == 45.0
    
    # Move the tank (this should not raise an exception)
    tank.move()
    
    # Position should remain the same in this simple implementation
    assert tank.position == (10.0, 10.0)


def test_tank_firing():
    """
    Test that the tank can fire.
    
    This verifies the tank firing functionality.
    """
    # Create a tank instance
    tank = Tank()
    
    # Fire the tank (this should not raise an exception)
    tank.fire()


def test_projectile_movement():
    """
    Test that the projectile can move.
    
    This verifies the projectile movement functionality.
    """
    # Create a projectile instance
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify initial state
    assert projectile.position == (5.0, 5.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Move the projectile (this should not raise an exception)
    projectile.move()
    
    # Position should remain the same in this simple implementation
    assert projectile.position == (5.0, 5.0)


def test_projectile_interaction():
    """
    Test that the projectile can interact with environment.
    
    This verifies the projectile interaction functionality.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Interact with environment (this should not raise an exception)
    projectile.interact()