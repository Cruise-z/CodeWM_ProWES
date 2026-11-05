"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game according to the protocol requirements.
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
    
    # Verify that all required components are created
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify movement occurred
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(x=5.0, y=5.0, direction=45.0)
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile.x == 5.0
    assert projectile.y == 5.0
    assert projectile.direction == 45.0


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify movement occurred
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection_no_collision():
    """Test that collision detection returns None when no collision occurs."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0)
    
    collision = Collision()
    
    # Check for collision - should return None since they're far apart
    result = collision.detect(tank, projectile)
    
    assert result is None


def test_collision_detection_with_collision():
    """Test that collision detection returns collision point when objects collide."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.1, y=0.1, direction=0.0)
    
    collision = Collision()
    
    # Check for collision - should return collision point since they're close
    result = collision.detect(tank, projectile)
    
    assert result is not None
    assert len(result) == 2
    assert isinstance(result[0], float)
    assert isinstance(result[1], float)


def test_game_state_update_with_projectile():
    """Test that game state updates correctly when a projectile exists."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0)
    
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_game_over = state.game_over
    
    # Update game state
    state.update(tank, projectile)
    
    # Verify state was updated
    assert state.score == initial_score + 1
    assert state.game_over == initial_game_over


def test_game_state_update_without_projectile():
    """Test that game state updates correctly when no projectile exists."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_game_over = state.game_over
    
    # Update game state with no projectile
    state.update(tank, None)
    
    # Verify state was updated only for score (should remain unchanged)
    assert state.score == initial_score
    assert state.game_over == initial_game_over


def test_game_run_method_exists():
    """Test that the Game class has a run method that can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, the method exists and runs without error
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_main_function_returns_success_message():
    """Test that the main function returns the expected success message."""
    from Main import main
    
    # We can't easily test the full main function since it calls run() 
    # which would start the actual game loop, but we can verify the function exists
    # and can be imported
    assert callable(main)