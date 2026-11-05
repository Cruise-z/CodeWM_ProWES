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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Since the move method prints to console, we just verify it doesn't raise an exception
    try:
        tank.move(distance=1.0)
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Verify that firing returns the expected string
    result = tank.fire()
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=5.0)
    
    # Since the move method prints to console, we just verify it doesn't raise an exception
    try:
        projectile.move(distance=1.0)
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_projectile_interaction():
    """Test that the Projectile class can interact with environment."""
    projectile = Projectile()
    
    # Verify that interaction returns the expected string
    result = projectile.interact()
    assert result == "Interaction completed"


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test with no collision
    tank_pos = (0.0, 0.0)
    proj_positions = [(2.0, 2.0), (3.0, 3.0)]
    result = collision.detect(tank_pos, proj_positions, collision_radius=1.0)
    assert result is None
    
    # Test with collision
    proj_positions_with_collision = [(0.5, 0.5), (2.0, 2.0)]
    result = collision.detect(tank_pos, proj_positions_with_collision, collision_radius=1.0)
    assert result == (0, 0)  # First projectile collides with tank


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with a projectile hit
    state.update(event="projectile_hit", damage=20)
    
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["health"] == 80


def test_state_reset():
    """Test that the State class can reset to initial state."""
    state = State()
    
    # Modify the state
    state.update(event="projectile_hit", damage=20)
    
    # Reset the state
    state.reset()
    
    # Verify it's back to initial state
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["round_number"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_integration():
    """Test that the Game class can run without exceptions."""
    game = Game()
    
    # Since run() calls methods that print to console, 
    # we just verify it doesn't raise an exception
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")