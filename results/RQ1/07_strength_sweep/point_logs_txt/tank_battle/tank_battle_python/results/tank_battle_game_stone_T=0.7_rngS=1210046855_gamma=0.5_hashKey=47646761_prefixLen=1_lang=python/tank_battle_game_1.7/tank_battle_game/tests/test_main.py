"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
from pathlib import Path

# Add the project root to the Python path to enable imports
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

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
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_tank_movement():
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    tank.move()


def test_tank_firing():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    tank.fire()


def test_projectile_movement():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.move()


def test_projectile_interaction():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    projectile.interact()


def test_collision_detection():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()


def test_state_get_state():
    """Test that the State.get_state() method returns a valid dictionary."""
    state = State()
    state_dict = state.get_state()
    assert isinstance(state_dict, dict)
    assert "score" in state_dict
    assert "round" in state_dict
    assert "game_over" in state_dict
    assert "winner" in state_dict
    assert "max_rounds" in state_dict
    assert "winning_score" in state_dict


def test_state_reset():
    """Test that the State.reset() method executes without errors."""
    state = State()
    state.reset()


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and calling methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components can be created
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    assert game is not None
    
    # Verify methods can be called
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect()
    state.update()
    game.run()
    
    # Verify state can be retrieved
    game_state = state.get_state()
    assert isinstance(game_state, dict)
    
    # Verify state can be reset
    state.reset()
    
    # Verify that the game can be run multiple times
    game.run()
    game.run()