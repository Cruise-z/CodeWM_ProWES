"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game running"


def test_tank_movement():
    """Test that the Tank class can be instantiated and has move method."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify initialization
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0
    
    # Verify that move method exists and can be called
    tank.move()


def test_projectile_movement():
    """Test that the Projectile class can be instantiated and has move method."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(1.0, 2.0))
    
    # Verify initialization
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (1.0, 2.0)
    
    # Verify that move method exists and can be called
    projectile.move()


def test_collision_detection():
    """Test that the Collision class can be instantiated and has detect method."""
    collision = Collision()
    
    # Verify that detect method exists and can be called
    result = collision.detect()
    
    # Since this is a stub implementation, it should return False
    assert result is False


def test_state_management():
    """Test that the State class can be instantiated and has required methods."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    expected_initial = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert initial_state == expected_initial
    
    # Verify that update method exists and can be called
    state.update()
    
    # After update, round should be incremented
    updated_state = state.get_state()
    assert updated_state["round"] == 2
    
    # Verify that set_state method works
    new_state_data = {"score": 100, "round": 5}
    state.set_state(new_state_data)
    final_state = state.get_state()
    assert final_state["score"] == 100
    assert final_state["round"] == 5
    
    # Verify that reset method works
    state.reset()
    reset_state = state.get_state()
    assert reset_state == expected_initial