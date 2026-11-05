"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision, CollisionResult
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Check that position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(x=10.0, y=10.0, direction=45.0)
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that a projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 10.0
    assert projectile.direction == 45.0


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection_no_collision():
    """Test that collision detection returns None when no collision occurs."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=5.0, y=5.0, direction=0.0)
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # Should return None since distance > threshold
    assert result is None


def test_collision_detection_with_collision():
    """Test that collision detection returns proper result when collision occurs."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # Should return a CollisionResult since distance < threshold
    assert isinstance(result, CollisionResult)
    assert result.collided is True
    assert result.object_type == "tank"
    assert result.impact_point_x == 0.0
    assert result.impact_point_y == 0.0


def test_state_update():
    """Test that the State class can update properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0)
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_health = state.health
    
    # Update state
    state.update(tank, projectile)
    
    # Check that state has been updated
    assert state.score == initial_score + 1
    assert state.health == initial_health - 0.1


def test_game_run_integration():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        # We're not actually running the full game loop here,
        # just testing that the methods can be called
        game.tank.move()
        game.tank.fire()
        game.collision.detect(game.tank, game.projectile)
        game.state.update(game.tank, game.projectile)
        assert True  # If we reach here, no exceptions were raised
    except Exception:
        assert False, "Game run integration test failed"


def test_main_functionality():
    """Integration test that verifies basic runtime wiring."""
    # Import main function
    from Main import main
    
    # Call main function
    result = main()
    
    # Verify the result
    assert result == "Game started successfully"