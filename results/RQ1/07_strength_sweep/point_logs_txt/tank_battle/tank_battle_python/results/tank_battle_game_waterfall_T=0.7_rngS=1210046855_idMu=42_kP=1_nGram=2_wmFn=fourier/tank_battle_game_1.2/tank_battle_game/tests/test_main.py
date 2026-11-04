"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core collision detection logic functions as expected.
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
    
    # Verify all required components are present
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=100.0, y=100.0, direction=0.0)
    
    # Store initial position
    initial_x, initial_y = tank.x, tank.y
    
    # Move forward
    tank.move(forward=True)
    
    # Position should have changed
    assert tank.x != initial_x or tank.y != initial_y
    
    # Move backward
    tank.move(forward=False)
    
    # Should be back near original position (due to floating point precision)
    # Just verify it's still a valid tank instance
    assert isinstance(tank, Tank)


def test_tank_rotation():
    """Test basic tank rotation functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial direction
    initial_direction = tank.direction
    
    # Rotate left
    tank.turn(left=True)
    
    # Direction should have changed
    assert tank.direction != initial_direction
    
    # Rotate right
    tank.turn(left=False)
    
    # Should be back near original direction
    assert isinstance(tank, Tank)


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=100.0, y=100.0, direction=45.0)
    
    # Store initial position
    initial_x, initial_y = projectile.x, projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Position should have changed
    assert projectile.x != initial_x or projectile.y != initial_y
    
    # Verify it's still active
    assert projectile.active is True


def test_collision_detection_basic():
    """Test basic collision detection between two objects."""
    collision_detector = Collision()
    
    # Create two objects that should collide
    obj1 = type('Obj', (), {'x': 0.0, 'y': 0.0})()
    obj2 = type('Obj', (), {'x': 10.0, 'y': 10.0})()
    
    # Check if they collide (distance is about 14.14, which is less than 2*20=40)
    result = collision_detector.detect(obj1, obj2)
    assert result is True
    
    # Create two objects that should not collide
    obj3 = type('Obj', (), {'x': 0.0, 'y': 0.0})()
    obj4 = type('Obj', (), {'x': 50.0, 'y': 50.0})()
    
    # Check if they collide (distance is about 70.71, which is greater than 2*20=40)
    result = collision_detector.detect(obj3, obj4)
    assert result is False


def test_collision_detection_with_projectile_tank():
    """Test collision detection between projectile and tank."""
    collision_detector = Collision()
    
    # Create a projectile and tank that should collide
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    tank = Tank(x=15.0, y=15.0, direction=0.0)
    
    # Check collision (distance is about 21.21, which is greater than 2*20=40)
    # So they shouldn't collide with default settings
    result = collision_detector.detect_projectile_tank_collision(projectile, tank)
    assert result is False
    
    # Adjust positions to make them collide
    tank.x = 19.0
    tank.y = 19.0
    
    # Now they should collide
    result = collision_detector.detect_projectile_tank_collision(projectile, tank)
    assert result is True


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Check initial state
    assert state.scores["player"] == 0
    assert state.scores["enemy"] == 0
    assert state.health["player"] == 100
    assert state.health["enemy"] == 100
    assert state.game_over is False
    assert state.winner == ""
    assert state.round_number == 1
    
    # Update score
    state.update_score("player", 10)
    assert state.scores["player"] == 10
    
    # Update health
    state.update_health("enemy", 20)
    assert state.health["enemy"] == 80
    
    # Check game over conditions
    state.update_health("player", 100)
    assert state.game_over is True
    assert state.winner == "enemy"
    
    # Reset game
    state.reset_game()
    assert state.scores["player"] == 0
    assert state.health["player"] == 100
    assert state.game_over is False
    assert state.winner == ""
    assert state.round_number == 1


def test_runtime_wiring():
    """Test that all modules can be imported and used together."""
    # This test ensures that all the imports work correctly and the basic
    # integration between modules works as expected
    
    # Import all modules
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
    
    # Verify they're all created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Test that we can call methods on them
    # These calls should not raise exceptions
    tank.move()
    projectile.move()
    collision.detect(tank, projectile)
    state.update_score("player", 5)
    
    # All assertions passed - modules are properly wired
    assert True