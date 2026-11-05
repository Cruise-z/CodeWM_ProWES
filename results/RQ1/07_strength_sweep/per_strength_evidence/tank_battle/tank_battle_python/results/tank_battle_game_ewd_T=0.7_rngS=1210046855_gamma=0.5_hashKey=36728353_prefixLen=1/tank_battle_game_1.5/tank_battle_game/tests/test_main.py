"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the main game components can be instantiated and wired together."""
    # Create all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Create the game with these components
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify component types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between tank and projectile."""
    # Create test tank and projectile
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test collision detection when objects are too far apart
    projectile_far = Projectile(position=(2.0, 2.0))
    result = collision.detect(tank, projectile_far)
    assert result is False


def test_game_run_method_exists():
    """Test that the game run method exists and can be called."""
    game = Game()
    
    # Verify the run method exists
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))
    
    # Verify we can call it without errors (it won't actually run the full game loop)
    try:
        game.run()
        run_success = True
    except Exception:
        run_success = False
    
    # Should not raise an exception
    assert run_success is True


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['round'] == 1
    assert initial_state['is_game_over'] is False
    assert initial_state['winner'] is None
    
    # Test state update
    state.update()
    updated_state = state.get_state()
    assert updated_state['score'] == 0  # No changes in mock implementation
    
    # Test setting custom state
    new_state = {'score': 500, 'health': 75}
    state.set_state(new_state)
    retrieved_state = state.get_state()
    assert retrieved_state['score'] == 500
    assert retrieved_state['health'] == 75
    
    # Test reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state['score'] == 0
    assert reset_state['health'] == 100
    assert reset_state['round'] == 1
    assert reset_state['is_game_over'] is False
    assert reset_state['winner'] is None


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Test tank initialization
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Test movement (should not raise exception)
    try:
        tank.move()
        move_success = True
    except Exception:
        move_success = False
    assert move_success is True
    
    # Test firing (should not raise exception)
    try:
        tank.fire()
        fire_success = True
    except Exception:
        fire_success = False
    assert fire_success is True


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Test projectile initialization
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test movement (should not raise exception)
    try:
        projectile.move()
        move_success = True
    except Exception:
        move_success = False
    assert move_success is True
    
    # Test interaction (should not raise exception)
    try:
        projectile.interact()
        interact_success = True
    except Exception:
        interact_success = False
    assert interact_success is True


def test_multiple_collision_detection():
    """Test detection of multiple collisions."""
    # Create test tanks and projectiles
    tanks = [
        Tank(position=(0.0, 0.0)),
        Tank(position=(5.0, 5.0))
    ]
    
    projectiles = [
        Projectile(position=(0.5, 0.5)),
        Projectile(position=(6.0, 6.0))
    ]
    
    # Create collision detector
    collision = Collision()
    
    # Test multiple collision detection
    collisions = collision.detect_multiple(tanks, projectiles)
    
    # Should find one collision (first tank with first projectile)
    assert len(collisions) == 1
    assert collisions[0] == (0, 0)
    
    # Test with no collisions
    far_projectiles = [
        Projectile(position=(10.0, 10.0)),
        Projectile(position=(15.0, 15.0))
    ]
    
    collisions = collision.detect_multiple(tanks, far_projectiles)
    assert len(collisions) == 0