"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling game events, updating game state, and determining game outcomes.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game mechanics.
    
    This class handles the main game loop, event processing, and coordination
    between game components like snake, food, and collision detection.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: The width of the game board in pixels
            board_height: The height of the game board in pixels
        """
        self._board_width = board_width
        self._board_height = board_height
        self._snake = Snake()
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        self._running = False
        self._clock = pygame.time.Clock()
        self._score = 0

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and handles game events
        until the game ends.
        
        Returns:
            str: The final game status ("QUIT", "BOUNDARY", "SELF")
        """
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode((self._board_width, self._board_height))
        
        # Set up game clock
        self._clock = pygame.time.Clock()
        
        # Mark game as running
        self._running = True
        
        # Main game loop
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                    return "QUIT"
                elif event.type == pygame.KEYDOWN:
                    # Handle key presses for snake direction changes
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
            
            # Render game
            self._render(screen)
            
            # Control game speed
            self._clock.tick(10)
        
        return "QUIT"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_status = self._collision.check_collision(self._snake, self._food)
        
        # Handle collision results
        if collision_status == "FOOD":
            # Snake ate food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        elif collision_status == "BOUNDARY" or collision_status == "SELF":
            # Game over conditions
            self._running = False

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 10, 10)
            )
        
        # Draw food
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 10, 10)
        )
        
        # Update display
        pygame.display.flip()