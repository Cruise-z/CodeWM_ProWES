"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank()
    
    # Call move method - should not raise any exceptions
    tank.move()
    
    # Verify tank properties remain intact
    assert tank.position_x == 0.0
    assert tank.position_y == 0.0
    assert tank.direction == 0.0
    assert tank.health == 100


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Call fire method and verify return value
    result = tank.fire()
    
    # In our implementation, fire should return True
    assert result is True


def test_projectile_movement():
    """Test that the Projectile can move without errors."""
    projectile = Projectile()
    
    # Set initial velocity to test movement
    projectile.velocity_x = 1.0
    projectile.velocity_y = 1.0
    
    # Store initial position
    initial_x = projectile.position_x
    initial_y = projectile.position_y
    
    # Call move method
    projectile.move()
    
    # Verify position has changed according to velocity
    assert projectile.position_x == initial_x + projectile.velocity_x
    assert projectile.position_y == initial_y + projectile.velocity_y


def test_projectile_interaction():
    """Test that the Projectile can interact without errors."""
    projectile = Projectile()
    
    # Call interact method - should not raise any exceptions
    projectile.interact()


def test_collision_detection():
    """Test that the Collision can detect without errors."""
    collision = Collision()
    
    # Call detect method and verify return value
    result = collision.detect()
    
    # In our implementation, detect should return False
    assert result is False


def test_state_update():
    """Test that the State can update without errors."""
    state = State()
    
    # Call update method - should not raise any exceptions
    state.update()
    
    # Verify state properties remain intact
    assert state.score == 0
    assert state.game_over is False
    assert state.winner is None


def test_game_run_method():
    """Test that the Game's run method executes without errors."""
    game = Game()
    
    # Call run method - should not raise any exceptions
    # Note: This doesn't actually test the full game loop functionality,
    # but verifies that all component methods can be called successfully
    game.run()


def test_runtime_wiring():
    """Test basic runtime wiring by importing and using all modules."""
    # Import all modules to ensure they can be imported and used
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to ensure everything works together
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all components are properly created
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify that the game components are correctly linked
    assert game.tank is tank
    assert game.projectile is projectile
    assert game.collision is collision
    assert game.state is state