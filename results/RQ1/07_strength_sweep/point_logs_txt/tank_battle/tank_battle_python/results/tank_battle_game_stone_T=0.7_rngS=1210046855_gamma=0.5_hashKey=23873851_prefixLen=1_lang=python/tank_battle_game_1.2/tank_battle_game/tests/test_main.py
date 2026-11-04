"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and
validates one small core rule from the game logic.
"""

import sys
from pathlib import Path

# Add the project root to the Python path to allow imports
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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test that collision detection returns expected result."""
    collision = Collision()
    result = collision.detect()
    assert result is True


def test_game_run_method_exists():
    """Test that the Game.run() method exists and is callable."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that tank movement and firing methods exist."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that projectile movement and interaction methods exist."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_state_management():
    """Test that state management works correctly."""
    state = State()
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))

    # Test initial state
    initial_state = state.get_state()
    assert 'score' in initial_state
    assert 'round' in initial_state
    assert 'game_over' in initial_state
    assert 'winner' in initial_state

    # Test state update
    state.update()
    updated_state = state.get_state()
    assert updated_state['score'] == 10
    assert updated_state['round'] == 1
    assert updated_state['game_over'] is False
    assert updated_state['winner'] is None


def test_runtime_wiring():
    """Test that all components can be imported and wired together correctly."""
    # Import all components
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all components are properly instantiated
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify that the game can access its components
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state