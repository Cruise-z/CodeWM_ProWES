"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can be initialized and has move method."""
    tank = Tank(position=(10.0, 20.0))
    assert tank is not None
    assert tank._position == (10.0, 20.0)
    
    # Test that move method exists and doesn't raise an exception
    tank.move()


def test_projectile_movement():
    """Test that the Projectile class can be initialized and moves correctly."""
    projectile = Projectile(
        position=(5.0, 15.0),
        velocity=(2.0, 3.0)
    )
    assert projectile is not None
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (2.0, 3.0)
    
    # Test movement
    initial_position = projectile._position
    projectile.move()
    expected_position = (initial_position[0] + projectile._velocity[0],
                         initial_position[1] + projectile._velocity[1])
    assert projectile._position == expected_position


def test_collision_detection():
    """Test that the Collision class can be initialized and detect method works."""
    collision = Collision()
    assert collision is not None
    
    # Create a tank and projectile for testing
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Test collision detection - should return True due to proximity
    result = collision.detect(tank, [projectile])
    assert result is True


def test_game_state_management():
    """Test that the State class can be initialized and manages state correctly."""
    state = State()
    assert state is not None
    
    # Test initial state values
    initial_state = state.get_state()
    assert initial_state["game_over"] is False
    assert initial_state["scores"]["player"] == 0
    assert initial_state["scores"]["enemy"] == 0
    assert initial_state["health"]["player"] == 100
    assert initial_state["health"]["enemy"] == 100
    assert initial_state["round_number"] == 1
    
    # Test modifying state
    state.add_score("player", 10)
    state.reduce_health("enemy", 25)
    state.next_round()
    
    updated_state = state.get_state()
    assert updated_state["scores"]["player"] == 10
    assert updated_state["health"]["enemy"] == 75
    assert updated_state["round_number"] == 2


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This test verifies that the game loop can execute
    # It doesn't check specific outcomes since those would require more complex mocking
    try:
        game.run()
        assert True  # If no exception was raised, the test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")