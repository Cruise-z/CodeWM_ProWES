"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at position (100, 100) with segment size 20
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement - snake should move right by 20 pixels
    assert snake.head == (120, 100)
    
    # Change direction to up
    snake.change_direction((0, -20))
    snake.move()
    
    # Verify new direction - snake should move up by 20 pixels
    assert snake.head == (120, 80)


def test_food_generation():
    """Test food generation functionality."""
    # Create food with default settings
    food = Food()
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (may be the same due to randomness, 
    # but we're testing the method works)
    assert food.position is not None


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector with default settings
    collision = Collision()
    
    # Test food collision - snake head at same position as food
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(snake_head, food_position) is True
    
    # Test food collision - snake head at different position
    snake_head = (100, 100)
    food_position = (120, 100)
    assert collision.check_food_collision(snake_head, food_position) is False
    
    # Test boundary collision - head inside boundaries
    snake_head = (100, 100)
    assert collision.check_boundary_collision(snake_head) is False
    
    # Test boundary collision - head outside boundaries (left)
    snake_head = (-10, 100)
    assert collision.check_boundary_collision(snake_head) is True
    
    # Test boundary collision - head outside boundaries (right)
    snake_head = (810, 100)
    assert collision.check_boundary_collision(snake_head) is True
    
    # Test boundary collision - head outside boundaries (top)
    snake_head = (100, -10)
    assert collision.check_boundary_collision(snake_head) is True
    
    # Test boundary collision - head outside boundaries (bottom)
    snake_head = (100, 610)
    assert collision.check_boundary_collision(snake_head) is True


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Create game instance
    game = Game()
    
    # Verify game components are initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify game state defaults
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_growth():
    """Test snake growth functionality."""
    # Create a snake at position (100, 100) with segment size 20
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Verify growth - snake should have 2 segments now
    assert len(snake.segments) == 2
    assert snake.segments[-1] == (100, 100)  # Tail should be at original head position


def test_snake_direction_change():
    """Test snake direction changing functionality."""
    # Create a snake at position (100, 100) with segment size 20
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial direction (right)
    assert snake._direction == (20, 0)
    
    # Change direction to up
    snake.change_direction((0, -20))
    assert snake._direction == (0, -20)
    
    # Change direction to down
    snake.change_direction((0, 20))
    assert snake._direction == (0, 20)
    
    # Change direction to left
    snake.change_direction((-20, 0))
    assert snake._direction == (-20, 0)
    
    # Try to reverse direction (should not change)
    snake.change_direction((20, 0))
    assert snake._direction == (-20, 0)  # Should remain left


def test_snake_reset():
    """Test snake reset functionality."""
    # Create a snake at position (100, 100) with segment size 20
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Grow the snake to have multiple segments
    snake.grow()
    snake.grow()
    
    # Verify multiple segments
    assert len(snake.segments) == 3
    
    # Change direction
    snake.change_direction((0, -20))
    
    # Reset the snake
    snake.reset()
    
    # Verify reset - should have only one segment at initial position
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == (20, 0)  # Default right direction


def test_food_reset():
    """Test food reset functionality."""
    # Create food with default settings
    food = Food()
    
    # Store original position
    old_position = food.position
    
    # Reset food
    food.reset()
    
    # Verify new position is different (or at least not None)
    assert food.position is not None
    # Note: We don't assert it's different because of potential randomness,
    # but we ensure the method executes without error


def test_game_over_conditions():
    """Test basic game over conditions."""
    # Create game instance
    game = Game()
    
    # Test boundary collision triggers game over
    # Set snake head to be outside boundaries
    game.snake = Snake(initial_position=(-10, 100), segment_size=20)
    
    # Manually call update to trigger collision check
    game.update_game_state()
    
    # Verify game over is triggered
    assert game.game_over is True


def test_game_restart():
    """Test game restart functionality."""
    # Create game instance
    game = Game()
    
    # Set game over state
    game.game_over = True
    game.score = 50
    
    # Restart game
    game.restart_game()
    
    # Verify game is restarted
    assert game.game_over is False
    assert game.score == 0
    assert game.snake is not None
    assert game.food is not None