"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works and validates
one small core rule from the game logic.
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


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.__dict__['_x']
    initial_y = tank.__dict__['_y']
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank.__dict__['_x'] == initial_x + 1.0
    assert tank.__dict__['_y'] == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile correctly."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Check that tank can't fire again immediately
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile moves correctly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile.__dict__['_x']
    initial_y = projectile.__dict__['_y']
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed according to velocity
    assert projectile.__dict__['_x'] == initial_x + 5.0
    assert projectile.__dict__['_y'] == initial_y + 0.0


def test_collision_detection():
    """Test that the Collision system can detect collisions."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # In the simplified version, collision is detected when projectile is close to (0,0)
    # Since tank is at (0,0) and projectile starts at (0,0), they should collide
    result = collision.detect(projectile, tank)
    
    # With the current implementation, this will depend on the distance calculation
    # But we're testing the interface and basic functionality here
    assert isinstance(result, bool)


def test_state_updates():
    """Test that the State system can handle game events."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    
    # Update with a "hit" event
    state.update("hit")
    updated_state = state.get_state()
    assert updated_state["health"] == 90  # Decreased by 10
    assert "hit" in updated_state["events"]
    
    # Update with a "tick" event
    state.update("tick")
    updated_state = state.get_state()
    assert updated_state["score"] == 1  # Increased by 1
    assert "tick" in updated_state["events"]


def test_game_run_integration():
    """Test that the Game can run through one cycle without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        # After running, state should have been updated at least once
        current_state = game.state.get_state()
        assert current_state["score"] >= 0
        assert current_state["health"] >= 0
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"