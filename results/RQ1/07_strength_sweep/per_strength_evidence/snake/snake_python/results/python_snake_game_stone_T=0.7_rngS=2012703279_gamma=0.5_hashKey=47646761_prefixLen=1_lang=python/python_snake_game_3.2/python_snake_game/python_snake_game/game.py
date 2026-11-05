"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game lifecycle.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the main game loop and event processing.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the game with board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height
        self._snake = Snake()
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        self._game_running = False

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game ends.
        
        Returns:
            str: Game status message indicating the outcome
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._board_width, self._board_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        self._game_running = True
        while self._game_running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key presses for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control the frame rate
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return "Game ended successfully"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_boundary_collision(self._snake) or
            self._collision.check_self_collision(self._snake)):
            self._game_running = False
            return
        
        # Check if snake ate the food
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Generate new food
            self._food.generate_food()

    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 10, 10)
            )
        
        # Draw the food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 10, 10)
        )
        
        # Update the display
        pygame.display.flip()