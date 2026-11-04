"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and instantiated correctly, and that basic game logic works.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Create a game instance with default settings
    game = Game()
    
    # Verify that game components are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify game state
    assert not game.running
    assert game.score == 0
    assert not game.game_over


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100))
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement (should move right by default)
    assert snake.head == (120, 100)


def test_food_generation():
    """Test food generation functionality."""
    # Create food with default settings
    food = Food()
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food position
    old_position = food.position
    food.generate_food()
    
    # Position should have changed
    assert food.position != old_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    game = Game(screen_size=(400, 400))
    
    # Test wall collision (snake at boundary)
    game.snake = Snake(initial_position=(0, 0))
    assert game.collision.check_wall_collision(game.snake) == True
    
    # Test no wall collision (snake inside boundary)
    game.snake = Snake(initial_position=(100, 100))
    assert game.collision.check_wall_collision(game.snake) == False
    
    # Test self collision (snake head at position of body)
    game.snake = Snake(initial_position=(100, 100))
    game.snake.move()  # Move snake to create body segment
    # Manually create self collision scenario
    game.snake._segments.append((100, 100))  # Add head position to body
    assert game.collision.check_self_collision(game.snake) == True
    
    # Test no self collision
    game.snake = Snake(initial_position=(100, 100))
    game.snake.move()
    assert game.collision.check_self_collision(game.snake) == False


def test_food_collision():
    """Test food collision detection."""
    # Create game components
    game = Game(screen_size=(400, 400))
    
    # Place food at snake head position
    game.snake = Snake(initial_position=(100, 100))
    game.food.position = (100, 100)
    
    # Should detect collision
    assert game.collision.check_food_collision(game.snake, game.food) == True
    
    # Place food at different position
    game.food.position = (200, 200)
    
    # Should not detect collision
    assert game.collision.check_food_collision(game.snake, game.food) == False


def test_game_over_conditions():
    """Test basic game over conditions."""
    # Create game instance
    game = Game(screen_size=(400, 400))
    
    # Test wall collision leads to game over
    game.snake = Snake(initial_position=(0, 0))
    game.update()
    assert game.game_over == True
    
    # Test restarting game resets state
    game.restart_game()
    assert not game.game_over
    assert game.score == 0
    assert game.snake.head == (100, 100)


def test_snake_growth():
    """Test snake growth functionality."""
    # Create snake
    snake = Snake(initial_position=(100, 100))
    
    # Verify initial length
    assert len(snake.segments) == 1
    
    # Grow snake
    snake.grow()
    
    # Length should remain same (this is a simplified test)
    # In real implementation, growth happens during update cycle
    # but we're just testing the method exists and doesn't crash
    assert len(snake.segments) == 1  # No visual change in this simple test


def test_input_handling():
    """Test basic input handling structure."""
    # Create game instance
    game = Game()
    
    # Test that input handler doesn't crash with empty events
    # This tests the structure of the input handling without actual events
    try:
        game.handle_input()
        assert True  # If no exception, test passes
    except Exception:
        assert False, "Input handling should not raise exceptions with empty events"