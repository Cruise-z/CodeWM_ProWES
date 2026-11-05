"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated correctly."""
    # Test that all required modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game has expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_basic_collision_detection():
    """Test one small core rule: collision detection between snake and food."""
    # Create a snake at position (5, 5)
    snake = Snake([(5, 5)])
    
    # Create food at the same position
    food = Food()
    food._position = (5, 5)  # Directly set position for testing
    
    # Check collision - should be True since they're at the same position
    result = Collision.check_food_collision(snake, food)
    assert result is True
    
    # Create food at different position
    food._position = (10, 10)
    
    # Check collision - should be False since they're at different positions
    result = Collision.check_food_collision(snake, food)
    assert result is False


def test_snake_movement():
    """Test that snake can move correctly."""
    # Create a snake at initial position
    initial_positions = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_positions)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    result = snake.move()
    
    # Check that movement was successful
    assert result == "Snake moved successfully"
    
    # Check that head has moved one step to the right (default direction)
    expected_new_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_new_head
    
    # Check that the body follows the head
    assert snake.segments[1] == initial_positions[0]
    assert snake.segments[2] == initial_positions[1]


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Create food instance
    food = Food(grid_width=20, grid_height=15)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Check that generation was successful
    assert result == "Food generated successfully"
    
    # Check that position has changed
    assert food.position != initial_position
    
    # Check that new position is within bounds
    x, y = food.position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_game_state():
    """Test that game state can be retrieved correctly."""
    # Create a game instance
    game = Game()
    
    # Get initial game state
    state = game.get_game_state()
    
    # Check that state contains expected keys
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state
    assert "score" in state
    
    # Check that initial state is correct
    assert state["game_over"] is False
    assert state["score"] == 0
    assert len(state["snake_segments"]) == 3  # Default snake length
    assert state["food_position"] is not None  # Food should have a position


def test_direction_change():
    """Test that snake direction can be changed."""
    # Create a snake
    snake = Snake()
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction to up
    result = snake.change_direction((0, -1))
    
    # Check that direction change was successful
    assert result == "Direction changed successfully"
    
    # Check that direction has changed
    assert snake._direction == (0, -1)
    
    # Try to change to invalid direction (180 degree turn)
    result = snake.change_direction((0, 1))
    assert result == "Invalid direction change: cannot turn 180 degrees"
    
    # Direction should remain unchanged
    assert snake._direction == (0, -1)


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create a snake at boundary position
    snake = Snake([(0, 10)])  # Head at left boundary
    
    # Check boundary collision - should be True
    result = Collision.check_boundary_collision(snake, 20, 15)
    assert result is True
    
    # Create a snake inside the grid
    snake = Snake([(10, 10)])
    
    # Check boundary collision - should be False
    result = Collision.check_boundary_collision(snake, 20, 15)
    assert result is False


def test_self_collision():
    """Test self-collision detection."""
    # Create a snake that will collide with itself
    # Snake segments form a cross shape that will cause self-collision
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head at (5,5) and body also at (5,5)
    
    # Check self collision - should be True
    result = Collision.check_self_collision(snake)
    assert result is True
    
    # Create a snake without self collision
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Check self collision - should be False
    result = Collision.check_self_collision(snake)
    assert result is False


def test_update_game_state():
    """Test that game state updates correctly."""
    # Create a game instance
    game = Game()
    
    # Store initial state
    initial_score = game.score
    initial_snake_segments = game._snake.segments[:]
    initial_food_position = game._food.position
    
    # Update game state
    game._update_game_state()
    
    # Score should remain the same since no food was eaten
    assert game.score == initial_score
    
    # Snake should have moved
    assert game._snake.segments != initial_snake_segments
    
    # Food position should remain the same (no food eaten)
    assert game._food.position == initial_food_position


def test_game_over_condition():
    """Test that game over condition is detected correctly."""
    # Create a game instance
    game = Game()
    
    # Set up a scenario where snake hits boundary
    # Move snake to hit left boundary
    game._snake = Snake([(0, 10)])
    
    # Update game state to trigger collision check
    game._update_game_state()
    
    # Game should be over due to boundary collision
    assert game._game_over is True


def test_protocol_compliance():
    """Verify that the test file includes all declared modules only."""
    # Verify that we've tested all the core modules mentioned in the protocol
    # These imports are checked at the top of the file
    
    # Test that we can access all the required classes
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of all classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # All instances should be created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None