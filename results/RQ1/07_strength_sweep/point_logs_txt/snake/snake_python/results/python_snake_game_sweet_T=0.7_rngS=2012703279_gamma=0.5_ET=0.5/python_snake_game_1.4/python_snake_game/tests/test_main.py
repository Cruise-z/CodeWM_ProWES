"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that all required modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    assert game is not None
    assert isinstance(game, Game)
    
    snake = Snake()
    assert snake is not None
    assert isinstance(snake, Snake)
    
    food = Food(20, 15)
    assert food is not None
    assert isinstance(food, Food)
    
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_basic_collision_detection():
    """Test one small core rule: collision detection between snake and food."""
    # Create a simple scenario
    snake = Snake([(5, 5)])  # Snake head at position (5, 5)
    food = Food(10, 10)      # Food at some position
    food._position = (5, 5)  # Place food at same position as snake head
    
    # Test collision detection
    result = Collision.check_collision(snake, food, 10, 10)
    
    # Verify collision occurred
    assert result["collided"] is True
    assert result["type"] == "food"
    
    # Test no collision when positions don't match
    food._position = (9, 9)  # Move food to different position
    result = Collision.check_collision(snake, food, 10, 10)
    
    # Verify no collision occurred
    assert result["collided"] is False
    assert result["type"] == "none"


def test_snake_movement():
    """Test that snake movement works correctly."""
    # Create snake at initial position
    initial_positions = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_positions)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head moved correctly
    expected_new_head = (6, 5)  # Moving right
    assert snake.head == expected_new_head
    
    # Verify the rest of the body followed
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_food_generation():
    """Test that food generation works correctly."""
    # Create food with fixed seed for reproducibility
    food = Food(10, 10, seed=42)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    new_position = food.generate_food()
    
    # Verify new position was generated
    assert new_position != initial_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10


def test_game_initialization():
    """Test that game initializes correctly."""
    game = Game(20, 15, 10)
    
    # Check properties
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.score == 0
    assert game.game_over is False
    
    # Check that game objects were created
    assert game._snake is not None
    assert game._food is not None


def test_game_over_conditions():
    """Test game over conditions."""
    # Test wall collision
    snake = Snake([(0, 5)])  # Head at left edge
    food = Food(10, 10)
    game = Game(10, 10)
    
    # Mock the snake and food in the game
    game._snake = snake
    game._food = food
    
    # Update game state (this should trigger wall collision)
    game._update_game_state()
    
    # Verify game over flag was set
    assert game.game_over is True


def test_score_increase():
    """Test that score increases when snake eats food."""
    # Create snake and food at same position
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Same position
    
    game = Game(10, 10)
    game._snake = snake
    game._food = food
    
    # Store initial score
    initial_score = game.score
    
    # Update game state (should trigger food collision)
    game._update_game_state()
    
    # Verify score increased
    assert game.score == initial_score + 1
    # Verify snake grew
    assert len(game._snake.segments) == 4  # Original 3 + 1 new segment


def test_snake_growth():
    """Test that snake grows when eating food."""
    # Create snake and food at same position
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Same position
    
    # Store initial segments
    initial_segments = snake.segments[:]
    
    # Grow snake
    snake.grow()
    
    # Verify snake grew
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Tail should be duplicated


def test_direction_change():
    """Test that snake direction changes properly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Moving right
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Verify direction changed
    assert snake._direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))  # Opposite of up
    
    # Direction should remain unchanged
    assert snake._direction == (0, -1)


def test_reset_game():
    """Test that game resets correctly."""
    # Create game and modify state
    game = Game(10, 10)
    
    # Modify game state
    game._score = 5
    game._game_over = True
    game._snake = Snake([(0, 0)])
    game._food = Food(10, 10)
    
    # Reset game
    game.reset_game()
    
    # Verify state reset
    assert game.score == 0
    assert game.game_over is False
    assert game._snake is not None
    assert game._food is not None
    # Verify snake is back to initial position
    assert game._snake.segments == [(5, 10), (4, 10), (3, 10)]