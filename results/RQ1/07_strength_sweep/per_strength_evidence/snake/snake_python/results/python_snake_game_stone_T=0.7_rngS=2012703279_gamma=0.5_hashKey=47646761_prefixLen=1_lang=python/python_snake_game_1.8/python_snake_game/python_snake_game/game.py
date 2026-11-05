"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the overall game flow and manages game components.
    
    This class handles the main game loop, user input processing, game state updates,
    and rendering of the game elements.
    """
    
    def __init__(self, screen_width: int = 640, screen_height: int = 480, 
                 cell_size: int = 10):
        """
        Initialize the game with specified screen dimensions and cell size.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            cell_size: The size of each grid cell in pixels
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._collision = Collision(screen_width, screen_height, cell_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Define colors
        self._colors = {
            "BACKGROUND": (0, 0, 0),
            "SNAKE": (0, 255, 0),
            "FOOD": (255, 0, 0),
            "TEXT": (255, 255, 255)
        }
    
    def _handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input to control the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key presses to change snake direction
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
        
        This includes moving the snake, checking for collisions, and handling food consumption.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_collision_with_self(self._snake) or
            self._collision.check_collision_with_boundaries(self._snake)):
            self._game_over = True
            return
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
    
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the background, snake, food, and score.
        """
        # Fill the screen with background color
        self._screen.fill(self._colors["BACKGROUND"])
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                self._colors["SNAKE"],
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            self._colors["FOOD"],
            pygame.Rect(
                self._food.position[0],
                self._food.position[1],
                self._cell_size,
                self._cell_size
            )
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, self._colors["TEXT"])
        self._screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game flow, processing input, updating state, and rendering.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self._game_over:
            # Handle input events
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Handle game over
        if self._game_over:
            # Display game over message
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, self._colors["TEXT"])
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            
            # Draw game over message
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait for a moment before quitting
            pygame.time.wait(2000)
            
            return "game_over"
        
        # If user quit the game
        return "quit"