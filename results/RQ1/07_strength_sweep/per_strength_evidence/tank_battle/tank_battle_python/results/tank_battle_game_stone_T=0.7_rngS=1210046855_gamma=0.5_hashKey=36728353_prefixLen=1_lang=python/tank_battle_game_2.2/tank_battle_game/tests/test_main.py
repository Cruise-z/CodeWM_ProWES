"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together correctly.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify that all required components are created
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Test movement - should not raise an exception
    tank.move(distance=1.0)
    
    # Test movement with custom distance
    tank.move(distance=5.0)


def test_tank_firing():
    """Test that the Tank can fire."""
    tank = Tank()
    
    # Test firing - should return a string indicating projectile fired
    result = tank.fire()
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Test movement - should not raise an exception
    projectile.move(distance=1.0)
    
    # Test movement with custom distance
    projectile.move(distance=3.0)


def test_projectile_interaction():
    """Test that the Projectile can interact."""
    projectile = Projectile()
    
    # Test interaction - should return a string indicating completion
    result = projectile.interact()
    assert result == "Interaction completed"


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision detection with objects that should collide
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test collision detection with objects that should not collide
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_updates():
    """Test that the State class can update game state."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test updating state with collision
    state.update(collision_detected=True)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["round_number"] == 2
    
    # Test updating state with projectile fired
    state.update(projectile_fired=True)
    updated_state = state.get_state()
    assert updated_state["score"] == 11
    
    # Test updating state with tank destroyed
    state.update(tank_destroyed=True)
    updated_state = state.get_state()
    assert updated_state["health"] == 75
    
    # Test resetting state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["round_number"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run():
    """Test that the Game can run without errors."""
    game = Game()
    
    # Test that run doesn't raise an exception
    try:
        game.run()
        # If we reach here, the run method completed successfully
        assert True
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")