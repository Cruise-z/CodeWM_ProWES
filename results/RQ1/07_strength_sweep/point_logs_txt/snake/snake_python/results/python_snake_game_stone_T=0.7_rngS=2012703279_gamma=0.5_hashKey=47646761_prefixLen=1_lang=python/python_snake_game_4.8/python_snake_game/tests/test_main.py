"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify game components are initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify game state defaults
    assert game.score == 0
    assert game.game_over is False
    assert game._speed == 100


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake with initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 5)
    
    # Move the snake
    snake.move()
    
    # Verify movement
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 5)


def test_food_generation():
    """Test food generation functionality."""
    # Create food with specific grid size
    food = Food(10, 10)
    
    # Verify initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (probabilistically)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    # Note: Due to randomness, we just verify the type and structure


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    collision = Collision(10, 10)
    
    # Create snake and food for testing
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Set food position to match snake head
    
    # Test collision with food
    assert collision.check_collision(snake, food) is True
    
    # Test self collision (no collision initially)
    snake_no_self_collision = Snake([(5, 5), (4, 5), (3, 5)])
    assert collision.check_self_collision(snake_no_self_collision) is False
    
    # Test boundary collision (within bounds)
    snake_in_bounds = Snake([(5, 5)])
    assert collision.check_boundary_collision(snake_in_bounds) is False
    
    # Test boundary collision (out of bounds)
    snake_out_of_bounds = Snake([(-1, 5)])
    assert collision.check_boundary_collision(snake_out_of_bounds) is True


def test_game_integration():
    """Test integration between game components."""
    # Create game instance
    game = Game(10, 10, 20, 100)
    
    # Verify game components work together
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial state
    assert game.score == 0
    assert game.game_over is False
    
    # Test snake movement through game update
    original_head = game._snake.head
    game._update_game_state()  # This will trigger snake movement
    new_head = game._snake.head
    
    # Head should have moved (since no collision in this simple test)
    assert new_head != original_head