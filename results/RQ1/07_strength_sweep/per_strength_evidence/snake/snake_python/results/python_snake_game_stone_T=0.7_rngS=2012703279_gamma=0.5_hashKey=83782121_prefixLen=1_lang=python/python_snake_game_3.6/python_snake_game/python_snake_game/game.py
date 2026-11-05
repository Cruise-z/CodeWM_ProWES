"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, user input, and coordination between
    the snake, food, and collision systems.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600, grid_size: int = 10):
        """
        Initialize the game with specified dimensions and grid size.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            grid_size: Size of each grid cell in pixels
        """
        self._window_width = window_width
        self._window_height = window_height
        self._grid_size = grid_size
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size, window_width, window_height)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame display
        pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Python Snake Game")

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food generation, and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 10
            self._food.generate_food(self._snake.segments)
        
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            
        # Check for boundary collision
        if self._collision.check_boundary_collision(
            self._snake, self._window_width, self._window_height, self._grid_size
        ):
            self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill the screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw food
        if not self._food.is_eaten:
            food_rect = pygame.Rect(
                self._food.position[0], 
                self._food.position[1], 
                self._grid_size, 
                self._grid_size
            )
            pygame.draw.rect(pygame.display.get_surface(), (255, 0, 0), food_rect)
        
        # Draw snake
        for segment in self._snake.segments:
            segment_rect = pygame.Rect(
                segment[0], 
                segment[1], 
                self._grid_size, 
                self._grid_size
            )
            pygame.draw.rect(pygame.display.get_surface(), (0, 255, 0), segment_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        pygame.display.get_surface().blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow including input handling,
        game state updates, and rendering.
        
        Returns:
            A string indicating the outcome of the game ('game_over' or 'quit')
        """
        # Initialize clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
            # Check if window was closed
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        # Return appropriate status
        if self._game_over:
            return "game_over"
        else:
            return "quit"

    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the score, resets the snake, and generates new food.
        """
        self._score = 0
        self._game_over = False
        self._snake.reset()
        self._food.generate_food(self._snake.segments)