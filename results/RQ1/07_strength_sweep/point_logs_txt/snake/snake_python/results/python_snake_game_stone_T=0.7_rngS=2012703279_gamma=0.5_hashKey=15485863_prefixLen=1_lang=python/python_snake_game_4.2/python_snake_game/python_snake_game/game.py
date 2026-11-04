"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class coordinates the game elements and controls the main game loop,
    handling user input, updating game state, and rendering the game screen.
    """
    
    def __init__(self, 
                 grid_width: int = 20,
                 grid_height: int = 15,
                 cell_size: int = 30,
                 initial_snake_position: Tuple[int, int] = (10, 7),
                 initial_direction: Tuple[int, int] = (1, 0),
                 game_speed: int = 10) -> None:
        """
        Initialize the Game with default parameters.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            cell_size: Size of each grid cell in pixels
            initial_snake_position: Starting position of the snake's head
            initial_direction: Initial movement direction of the snake
            game_speed: Base speed of the game (moves per second)
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._game_speed = game_speed
        
        # Create game elements
        self._snake = Snake(initial_snake_position, initial_direction)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.display.set_caption("Snake Game")
        self._screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        self._clock = pygame.time.Clock()
        
    def _handle_events(self) -> None:
        """Handle pygame events such as keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update game state.
        
        Moves the snake, checks for collisions, and generates new food when needed.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Increase score
            self._score += 1
            # Generate new food
            self._food.generate_food(self._snake.body)
        
        # Check for wall collision
        if self._collision.check_wall_collision(self._snake.head):
            self._game_over = True
        
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
    
    def _draw(self) -> None:
        """Draw the current game state to the screen."""
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw the food
        if self._food.is_generated():
            rect = pygame.Rect(
                self._food.position[0] * self._cell_size,
                self._food.position[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (255, 0, 0), rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ('quit' or 'game_over')
        """
        # Generate initial food
        self._food.generate_food(self._snake.body)
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(self._game_speed)
            
            # Check if user wants to quit
            if self._game_over:
                running = False
        
        # Display game over message
        if self._game_over:
            font = pygame.font.Font(None, 72)
            text = font.render("Game Over!", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self._grid_width * self._cell_size // 2,
                                              self._grid_height * self._cell_size // 2))
            self._screen.blit(text, text_rect)
            pygame.display.flip()
            
            # Wait a moment before quitting
            pygame.time.wait(2000)
            
            return "game_over"
        else:
            return "quit"