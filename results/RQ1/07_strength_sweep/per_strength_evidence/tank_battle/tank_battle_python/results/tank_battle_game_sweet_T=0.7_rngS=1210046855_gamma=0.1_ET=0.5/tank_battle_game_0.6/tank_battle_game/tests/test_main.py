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
    
    # Test no collision when objects are far apart
    projectile_far = Projectile(position=(15.0, 0.0))
    result = collision.detect(tank, projectile_far)
    assert result is False


def test_state_update():
    """
    Test that the game state can be updated correctly.
    
    This verifies the core rule for updating game state.
    """
    # Create state manager
    state = State()
    
    # Verify initial state
    initial_data = state.game_data
    assert initial_data["score"] == 0
    assert initial_data["round_number"] == 1
    assert initial_data["game_over"] is False
    assert initial_data["winner"] is None
    
    # Update state
    state.update()
    
    # Verify updated state
    updated_data = state.game_data
    assert updated_data["score"] == 10
    assert updated_data["round_number"] == 1
    assert updated_data["game_over"] is False
    assert updated_data["winner"] is None
    
    # Update state again to trigger win condition
    state.update()
    final_data = state.game_data
    assert final_data["score"] == 20
    assert final_data["game_over"] is False
    assert final_data["winner"] is None
    
    # Reset state and verify
    state.reset()
    reset_data = state.game_data
    assert reset_data["score"] == 0
    assert reset_data["game_over"] is False
    assert reset_data["winner"] is None


def test_tank_movement():
    """
    Test that tank movement functionality works.
    
    This is a basic verification that the tank component exists and can be called.
    """
    tank = Tank()
    
    # This test mainly ensures the method exists and doesn't crash
    # Actual movement logic would be tested in more detailed unit tests
    try:
        tank.move()
        assert True  # If we get here without exception, test passes
    except Exception:
        pytest.fail("Tank.move() raised an exception")


def test_projectile_movement():
    """
    Test that projectile movement functionality works.
    
    This is a basic verification that the projectile component exists and can be called.
    """
    projectile = Projectile()
    
    # This test mainly ensures the method exists and doesn't crash
    # Actual movement logic would be tested in more detailed unit tests
    try:
        projectile.move()
        assert True  # If we get here without exception, test passes
    except Exception:
        pytest.fail("Projectile.move() raised an exception")


def test_projectile_interaction():
    """
    Test that projectile interaction functionality works.
    
    This is a basic verification that the projectile component exists and can be called.
    """
    projectile = Projectile()
    
    # This test mainly ensures the method exists and doesn't crash
    # Actual interaction logic would be tested in more detailed unit tests
    try:
        projectile.interact()
        assert True  # If we get here without exception, test passes
    except Exception:
        pytest.fail("Projectile.interact() raised an exception")