"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class handles the game loop, user input, and coordination between
    game entities like the snake, food, and collision detection system.
    """
    
    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: Width of the game board in pixels.
            board_height: Height of the game board in pixels.
        """
        self._board_width = board_width
        self._board_height = board_height
        self._snake = Snake()
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        self._score = 0
        self._game_running = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        the player quits or loses.
        
        Returns:
            str: Status message indicating successful execution.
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
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render(screen)
            
            # Control the frame rate
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return "Game executed successfully"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and updates the score
        when food is eaten.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_boundary_collision(self._snake):
            self._game_running = False
            return
            
        if self._collision.check_self_collision(self._snake):
            self._game_running = False
            return
            
        # Check if snake ate the food
        if self._collision.check_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Generate new food
            self._food.generate_food()
            
            # Increase score
            self._score += 1
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on.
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
        food_pos = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 10, 10)
        )
        
        # Update the display
        pygame.display.flip()