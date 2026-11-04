"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the game's ability to initialize and run a minimal game cycle.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components were created correctly
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    
    # Clean up
    pygame.quit()


def test_basic_game_cycle():
    """
    Test a minimal game cycle to ensure core functionality works.
    This test focuses on the basic runtime wiring and one small core rule.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify initial state
    assert game.running is False
    assert game.score == 0
    assert len(game.snake.get_all_positions()) == 1  # Snake starts with one segment
    
    # Test snake movement (no direction change yet)
    initial_positions = game.snake.get_all_positions().copy()
    game.snake.move()
    after_move_positions = game.snake.get_all_positions()
    
    # Snake should have moved one segment right (default direction)
    expected_head_x = initial_positions[0][0] + game.segment_size
    expected_head_y = initial_positions[0][1]
    
    assert after_move_positions[0] == (expected_head_x, expected_head_y)
    
    # Test food generation
    snake_positions = game.snake.get_all_positions()
    game.food.generate_food(snake_positions)
    
    # Food should be generated and marked as not eaten
    assert not game.food.is_eaten
    
    # Test collision detection with empty space (no collisions expected)
    head = game.snake.get_head_position()
    food_pos = game.food.get_position()
    all_positions = game.snake.get_all_positions()
    
    collisions = game.collision.check_collision(head, food_pos, all_positions)
    
    # No collisions should occur in this basic test
    assert collisions["food"] is False
    assert collisions["self"] is False
    assert collisions["boundary"] is False
    
    # Clean up
    pygame.quit()