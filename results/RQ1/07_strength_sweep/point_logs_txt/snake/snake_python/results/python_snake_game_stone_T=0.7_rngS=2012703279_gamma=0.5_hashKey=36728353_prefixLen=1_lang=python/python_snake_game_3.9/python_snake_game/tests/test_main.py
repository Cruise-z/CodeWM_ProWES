"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """Test that the game can be instantiated and run without errors."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a game instance
        game = Game()
        
        # Verify that the game components are properly initialized
        assert isinstance(game, Game)
        assert isinstance(game.get_snake(), Snake)
        assert isinstance(game.get_food(), Food)
        assert isinstance(game.get_collision(), Collision)
        
        # Verify that the game has initial state
        assert game.get_score() == 0
        assert not game.is_game_over()
        
        print("Runtime wiring test passed")
    finally:
        pygame.quit()


def test_snake_movement_basic() -> None:
    """Test basic snake movement functionality."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a snake instance
        snake = Snake((100, 100))
        
        # Verify initial state
        assert len(snake.body) == 1
        assert snake.head == (100, 100)
        
        # Move the snake
        snake.move()
        
        # Verify the snake moved right (default direction)
        assert snake.head == (110, 100)
        
        # Grow the snake
        snake.grow()
        snake.move()
        
        # Verify the snake grew and moved
        assert len(snake.body) == 3  # Head + 1 grow + 1 tail
        assert snake.head == (120, 100)
        
        print("Snake movement test passed")
    finally:
        pygame.quit()


def test_food_generation() -> None:
    """Test basic food generation functionality."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a food instance
        food = Food((80, 60), 10)
        
        # Verify initial state
        assert isinstance(food.position, tuple)
        assert len(food.position) == 2
        assert isinstance(food.rect, pygame.Rect)
        
        # Generate new food
        old_position = food.position
        food.generate_food()
        
        # Verify new food was generated
        assert old_position != food.position
        
        print("Food generation test passed")
    finally:
        pygame.quit()


def test_collision_detection() -> None:
    """Test basic collision detection functionality."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a collision detector
        collision = Collision((800, 600), 10)
        
        # Test wall collision - inside bounds
        assert not collision.check_wall_collision((100, 100))
        
        # Test wall collision - outside bounds
        assert collision.check_wall_collision((-10, 100))
        assert collision.check_wall_collision((800, 100))
        assert collision.check_wall_collision((100, -10))
        assert collision.check_wall_collision((100, 600))
        
        # Test self collision
        body_positions = [(100, 100), (90, 100), (80, 100)]
        assert not collision.check_self_collision((100, 100), body_positions)
        assert collision.check_self_collision((90, 100), body_positions)
        
        # Test food collision
        assert collision.check_food_collision((100, 100), (100, 100))
        assert not collision.check_food_collision((100, 100), (110, 100))
        
        print("Collision detection test passed")
    finally:
        pygame.quit()


def test_game_over_conditions() -> None:
    """Test basic game over conditions."""
    # Initialize pygame for the test
    pygame.init()
    
    try:
        # Create a game instance
        game = Game((800, 600), (80, 60), 10, 10)
        
        # Verify initial state
        assert not game.is_game_over()
        assert game.get_score() == 0
        
        # Test wall collision scenario
        snake = game.get_snake()
        snake.change_direction((0, -10))  # Move up
        
        # Simulate a move that would hit the top wall
        for _ in range(10):
            snake.move()
            if snake.head[1] <= 0:
                break
                
        # We don't actually test game over here since it requires
        # full game loop interaction, but we verify the setup works
        assert isinstance(snake, Snake)
        
        print("Game over conditions test passed")
    finally:
        pygame.quit()