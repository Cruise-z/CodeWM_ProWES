"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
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
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_returns_string():
    """Test that the game run method returns a string."""
    game = Game()
    result = game.run()
    
    assert isinstance(result, str)
    assert result == "Game is running"


def test_tank_movement():
    """Test that tank movement works correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Move forward
    new_position = tank.move(1.0)
    assert new_position == (0.0, 5.0)  # Moving north
    
    # Move backward
    new_position = tank.move(-1.0)
    assert new_position == (0.0, 0.0)  # Back to origin


def test_tank_turning():
    """Test that tank turning works correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Turn right (clockwise)
    new_direction = tank.turn(90.0)
    assert new_direction == 90.0
    
    # Turn left (counter-clockwise)
    new_direction = tank.turn(-45.0)
    assert new_direction == 45.0
    
    # Turn beyond 360 degrees
    new_direction = tank.turn(370.0)
    assert new_direction == 10.0  # 370 % 360 = 10


def test_tank_firing():
    """Test that tank firing works correctly."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Fire projectile
    projectile_params = tank.fire()
    assert projectile_params == (10.0, 20.0, 45.0)
    
    # Try to fire again while on cooldown
    projectile_params = tank.fire()
    assert projectile_params is None
    
    # Update tank to remove cooldown
    tank.update()
    
    # Now fire again
    projectile_params = tank.fire()
    assert projectile_params == (10.0, 20.0, 45.0)


def test_projectile_movement():
    """Test that projectile movement works correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=5.0)
    
    # Activate projectile
    projectile.activate(10.0, 10.0, 0.0)
    
    # Move projectile
    new_position = projectile.move()
    assert new_position == (15.0, 10.0)  # Moving east


def test_projectile_interaction():
    """Test that projectile interaction works correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=5.0)
    projectile.activate(10.0, 10.0, 0.0)
    
    # Create a simple tank-like object for testing
    class MockTank:
        def __init__(self, x, y):
            self._x = x
            self._y = y
        
        @property
        def position(self):
            return (self._x, self._y)
    
    # Test interaction with nearby object
    tank_nearby = MockTank(15.0, 10.0)  # Within 10 units
    interaction_result = projectile.interact(tank_nearby)
    assert interaction_result is True
    assert not projectile.active  # Projectile should be deactivated
    
    # Reactivate projectile
    projectile.activate(10.0, 10.0, 0.0)
    
    # Test interaction with distant object
    tank_far = MockTank(50.0, 50.0)  # Far away
    interaction_result = projectile.interact(tank_far)
    assert interaction_result is False
    assert projectile.active  # Projectile should remain active


def test_collision_detection():
    """Test that collision detection works correctly."""
    collision = Collision()
    
    # Create simple objects with positions
    class MockObject:
        def __init__(self, x, y):
            self._x = x
            self._y = y
        
        @property
        def position(self):
            return (self._x, self._y)
    
    # Objects that are close
    obj1 = MockObject(0.0, 0.0)
    obj2 = MockObject(5.0, 0.0)  # 5 units apart
    
    # Objects that are far
    obj3 = MockObject(0.0, 0.0)
    obj4 = MockObject(15.0, 0.0)  # 15 units apart
    
    # Test collision detection with default threshold
    assert collision.detect(obj1, obj2) is True
    assert collision.detect(obj3, obj4) is False
    
    # Test collision with custom threshold
    assert collision.detect(obj1, obj2, threshold=10.0) is True
    assert collision.detect(obj3, obj4, threshold=10.0) is False


def test_state_management():
    """Test that state management works correctly."""
    state = State()
    
    # Initial state
    assert state.get_game_status() == "waiting"
    assert state.get_round_number() == 1
    assert state.scores == {}
    assert state.health == {}
    
    # Update state with actions
    state.update("tank_1", "hit")
    assert state.get_score("tank_1") == 10
    assert state.get_health("tank_1") == 90
    
    state.update("tank_1", "fire")
    assert state.get_health("tank_1") == 89
    
    state.update("tank_1", "destroy")
    assert state.get_score("tank_1") == 60
    assert state.get_health("tank_1") == 0
    
    # Check leaderboard
    leaderboard = state.get_leaderboard()
    assert leaderboard == {"tank_1": 60}
    
    # Advance to next round
    state.next_round()
    assert state.get_round_number() == 2
    assert state.get_health("tank_1") == 100  # Health reset
    
    # Check game end conditions
    state.set_game_status("ended")
    assert state.get_game_status() == "ended"
    
    # Reset state
    state.reset()
    assert state.get_game_status() == "waiting"
    assert state.get_round_number() == 1
    assert state.scores == {}
    assert state.health == {}