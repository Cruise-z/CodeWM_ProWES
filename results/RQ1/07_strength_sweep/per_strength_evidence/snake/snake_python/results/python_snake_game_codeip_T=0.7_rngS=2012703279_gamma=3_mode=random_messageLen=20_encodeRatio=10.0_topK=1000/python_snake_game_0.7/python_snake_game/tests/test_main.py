"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake, Position
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food(20, 15)
        
        # Test Collision instantiation
        collision = Collision(20, 15)
        
        # Verify that the game components are properly initialized
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
        # Verify component relationships
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        
        print("Runtime wiring test passed")
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        raise


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at initial position
    initial_pos = Position(10, 10)
    snake = Snake(initial_pos)
    
    # Verify initial state
    assert snake.head == initial_pos
    assert len(snake.body) == 1
    assert snake.body[0] == initial_pos
    
    # Move the snake
    snake.move()
    
    # Verify movement - snake should have moved one step to the right (default direction)
    expected_new_head = Position(11, 10)
    assert snake.head == expected_new_head
    assert len(snake.body) == 1  # Body length unchanged before growth
    
    # Change direction and move again
    snake.change_direction((0, 1))  # Move down
    snake.move()
    
    # Verify new position
    expected_new_head = Position(11, 11)
    assert snake.head == expected_new_head
    assert len(snake.body) == 1
    
    print("Core rule snake movement test passed")


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    # Create food with a specific grid size
    grid_width, grid_height = 20, 15
    food = Food(grid_width, grid_height)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos.x < grid_width
    assert 0 <= pos.y < grid_height
    
    # Generate new food and verify it's different
    old_pos = food.position
    food._generate_food()
    new_pos = food.position
    
    # Positions might be the same due to randomness, but should be within bounds
    assert 0 <= new_pos.x < grid_width
    assert 0 <= new_pos.y < grid_height
    
    print("Core rule food generation test passed")


def test_core_rule_collision_detection():
    """Test the basic collision detection functionality."""
    # Create a collision detector
    grid_width, grid_height = 20, 15
    collision = Collision(grid_width, grid_height)
    
    # Test self collision case
    snake_body = [
        Position(10, 10),  # Head
        Position(9, 10),   # Body segment
        Position(8, 10)    # Body segment
    ]
    
    # Head at body position should cause self collision
    self_collision, boundary_collision, food_collision = collision.check_collision(
        Position(9, 10),  # Head at body position
        snake_body,
        Position(15, 15)  # Food position
    )
    
    assert self_collision is True
    assert boundary_collision is False
    assert food_collision is False
    
    # Test boundary collision case
    self_collision, boundary_collision, food_collision = collision.check_collision(
        Position(-1, 10),  # Head outside left boundary
        snake_body,
        Position(15, 15)   # Food position
    )
    
    assert self_collision is False
    assert boundary_collision is True
    assert food_collision is False
    
    # Test food collision case
    self_collision, boundary_collision, food_collision = collision.check_collision(
        Position(15, 15),  # Head at food position
        snake_body,
        Position(15, 15)   # Food position
    )
    
    assert self_collision is False
    assert boundary_collision is False
    assert food_collision is True
    
    print("Core rule collision detection test passed")


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Test default initialization
    game = Game()
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._game_over is False
    assert game._score == 0
    
    # Test custom initialization
    game_custom = Game(30, 25)
    
    assert game_custom._grid_width == 30
    assert game_custom._grid_height == 25
    
    print("Game initialization test passed")


if __name__ == "__main__":
    # Run all tests
    try:
        test_runtime_wiring()
        test_core_rule_snake_movement()
        test_core_rule_food_generation()
        test_core_rule_collision_detection()
        test_game_initialization()
        print("All tests passed!")
    except Exception as e:
        print(f"Test failed with error: {e}")
        sys.exit(1)