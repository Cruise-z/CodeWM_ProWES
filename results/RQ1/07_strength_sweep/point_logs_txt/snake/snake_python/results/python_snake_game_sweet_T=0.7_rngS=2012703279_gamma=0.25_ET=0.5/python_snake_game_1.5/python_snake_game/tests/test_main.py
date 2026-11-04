"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the core domain logic
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the basic runtime wiring works correctly."""
    # Test that we can create instances of all core classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test basic properties
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(snake, '_segments')
    assert hasattr(food, '_position')
    assert hasattr(collision, '_grid_width')


def test_core_rule_snake_movement():
    """Test one small core rule: snake movement logic."""
    # Create a snake with a known initial position
    initial_segments = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 10)
    assert snake.get_direction() == (1, 0)  # Right direction
    
    # Move the snake
    result = snake.move()
    
    # Verify movement result
    assert result == "Snake moved successfully"
    
    # Verify new head position (should be one step to the right)
    expected_new_head = (6, 10)
    assert snake.head == expected_new_head
    
    # Verify that the rest of the segments shifted
    expected_segments = [expected_new_head, (5, 10), (4, 10)]
    assert snake.segments == expected_segments


def test_core_rule_food_generation():
    """Test one small core rule: food generation logic."""
    # Create food with specific grid size
    grid_width = 10
    grid_height = 8
    food = Food(grid_width, grid_height)
    
    # Verify initial position is set
    assert hasattr(food, '_position')
    
    # Generate new food
    result = food.generate_food()
    
    # Verify result
    assert result == "Food generated successfully"
    
    # Verify position is within grid bounds
    x, y = food.position
    assert 0 <= x < grid_width
    assert 0 <= y < grid_height


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection logic."""
    # Create a collision detector
    grid_width = 10
    grid_height = 8
    collision = Collision(grid_width, grid_height)
    
    # Test wall collision - snake at boundary
    snake_at_boundary = Snake([(grid_width, 5)])  # Head at right boundary
    assert collision.check_wall_collision(snake_at_boundary) == True
    
    # Test wall collision - snake inside boundary
    snake_inside = Snake([(5, 5)])
    assert collision.check_wall_collision(snake_inside) == False
    
    # Test self collision - snake with head overlapping body
    snake_self_collision = Snake([(5, 5), (4, 5), (5, 5)])  # Head overlaps body
    assert collision.check_self_collision(snake_self_collision) == True
    
    # Test self collision - snake without self collision
    snake_no_self_collision = Snake([(5, 5), (4, 5), (3, 5)])
    assert collision.check_self_collision(snake_no_self_collision) == False
    
    # Test food collision - snake head at food position
    snake_at_food = Snake([(5, 5)])
    food_at_same_pos = Food()
    food_at_same_pos._position = (5, 5)
    assert collision.check_food_collision(snake_at_food, food_at_same_pos) == True
    
    # Test food collision - snake head not at food position
    snake_not_at_food = Snake([(5, 5)])
    food_not_at_same_pos = Food()
    food_not_at_same_pos._position = (6, 6)
    assert collision.check_food_collision(snake_not_at_food, food_not_at_same_pos) == False


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify that game components are initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Verify default values
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._game_over == False
    assert game._score == 0
    
    # Verify that components are properly instantiated
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_reset():
    """Test that the game can be reset correctly."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    result = game.reset_game()
    
    # Verify reset result
    assert result == "Game reset successfully"
    
    # Verify state is reset
    assert game._score == 0
    assert game._game_over == False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_change_snake_direction():
    """Test changing snake direction."""
    game = Game()
    
    # Change direction
    result = game.change_snake_direction((-1, 0))  # Left
    
    # Verify result
    assert result == "Direction changed successfully"
    
    # Verify direction changed
    assert game._snake.get_direction() == (-1, 0)
    
    # Try invalid direction change (180 degree turn)
    result = game.change_snake_direction((1, 0))  # Right (opposite)
    assert result == "Invalid direction change (cannot turn 180 degrees)"
    
    # Verify direction didn't change
    assert game._snake.get_direction() == (-1, 0)