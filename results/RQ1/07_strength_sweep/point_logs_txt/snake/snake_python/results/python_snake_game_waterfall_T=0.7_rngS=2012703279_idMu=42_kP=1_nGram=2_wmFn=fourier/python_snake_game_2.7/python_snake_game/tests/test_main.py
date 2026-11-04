"""
Protocol-level test for the Snake Game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test verifies that the main components can be instantiated
    and that the game can be initialized without errors.
    """
    # Initialize Pygame (required for some components)
    pygame.init()
    
    # Test that we can create a Game instance
    game = Game()
    
    # Verify game components were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.running == False
    assert game.score == 0
    
    # Clean up
    pygame.quit()


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between snake and food.
    
    This test verifies that the collision system correctly identifies
    when the snake head touches the food.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create game components with fixed sizes for predictable testing
    game = Game(screen_width=400, screen_height=400, segment_size=20, fps=10)
    
    # Manually set up a scenario where snake head touches food
    # Position snake at (20, 20) - first segment
    game.snake.segments = [(20, 20)]
    game.snake.direction = (1, 0)  # Moving right
    
    # Position food at the same location as snake head
    game.food.position = (20, 20)
    game.food.is_eaten = False
    
    # Get positions for collision check
    snake_positions = game.snake.get_all_positions()
    snake_head = game.snake.get_head_position()
    food_position = game.food.get_position()
    
    # Check collision
    collisions = game.collision.check_collision(
        snake_head=snake_head,
        snake_positions=snake_positions,
        food_position=food_position
    )
    
    # Verify collision with food occurred
    assert collisions['with_food'] == True
    assert collisions['with_self'] == False
    assert collisions['with_boundary'] == False
    
    # Test that after eating, food is marked as eaten
    if collisions['with_food']:
        game.snake.grow()
        game.food.mark_as_eaten()
        assert game.food.is_food_eaten() == True
    
    # Clean up
    pygame.quit()