"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_data = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False
    }
    assert state._game_data == expected_data


def test_game_components_existence():
    """Test that Game instance has all required components."""
    game = Game()
    
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test the core rule of collision detection returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_state_update():
    """Test the core rule of state update modifies game data."""
    state = State()
    initial_score = state._game_data['score']
    initial_health = state._game_data['health']
    initial_level = state._game_data['level']
    initial_game_over = state._game_data['game_over']
    
    # Call update to modify state
    state.update()
    
    # Verify that state was updated
    assert state._game_data['score'] == initial_score + 10
    assert state._game_data['health'] == initial_health
    assert state._game_data['level'] == initial_level
    assert state._game_data['game_over'] == initial_game_over


def test_runtime_wiring():
    """Test basic runtime wiring by running game methods."""
    game = Game()
    
    # These calls should not raise exceptions
    game._tank.move()
    game._tank.fire()
    game._projectile.move()
    game._projectile.interact()
    collision_result = game._collision.detect()
    game._state.update()
    
    # Verify collision detection returns a boolean
    assert isinstance(collision_result, bool)
    
    # Verify that state was updated
    assert game._state._game_data['score'] == 10