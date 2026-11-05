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
    expected_position = (7.0, 18.0)  # 5+2, 15+3
    assert projectile._position == expected_position


def test_collision_detection():
    """Test that the Collision class can be initialized and detect collisions."""
    collision = Collision()
    assert collision is not None
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (0.5, 0.5) - within collision threshold
    projectile = Projectile(position=(0.5, 0.5))
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    assert result is True


def test_game_state_management():
    """Test that the State class can be initialized and manages state correctly."""
    state = State()
    assert state is not None
    assert state._game_over is False
    assert state._scores["player"] == 0
    assert state._scores["enemy"] == 0
    assert state._health["player"] == 100
    assert state._health["enemy"] == 100
    assert state._round_number == 1
    
    # Test state updates
    state.add_score("player", 10)
    assert state._scores["player"] == 10
    
    state.reduce_health("enemy", 25)
    assert state._health["enemy"] == 75
    
    state.next_round()
    assert state._round_number == 2
    
    # Test getting state
    current_state = state.get_state()
    assert "game_over" in current_state
    assert "scores" in current_state
    assert "health" in current_state
    assert "round_number" in current_state


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()


def test_runtime_wiring():
    """Test basic runtime wiring by ensuring all components work together."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify they are all properly instantiated
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that the game has references to these components
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state