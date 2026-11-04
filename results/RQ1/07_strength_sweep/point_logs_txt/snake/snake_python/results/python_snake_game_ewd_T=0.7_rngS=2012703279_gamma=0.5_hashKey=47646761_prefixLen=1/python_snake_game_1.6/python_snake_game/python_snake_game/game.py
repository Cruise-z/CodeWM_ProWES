"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display using Pygame.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game components.
    
    This class handles the initialization of game objects, processes user input,
    updates game state, checks for collisions, and renders the game display.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, cell_size: int = 10):
        """
        Initialize the game with specified screen dimensions and cell size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake((screen_width // 2, screen_height // 2))
        self._food = Food(screen_width, screen_height, cell_size)
        self._collision = Collision(screen_width, screen_height, cell_size)
        
        # Game state
        self._running = True
        self._score = 0
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for snake direction
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -self._cell_size))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, self._cell_size))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-self._cell_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((self._cell_size, 0))
                    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake) or 
            self._collision.check_self_collision(self._snake)):
            self._running = False
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.get_segments())
            
    def _render_display(self) -> None:
        """
        Render the game display including snake, food, and score.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0), 
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
            
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0), 
            pygame.Rect(food_pos[0], food_pos[1], self._cell_size, self._cell_size)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game flow including event handling, state updates,
        and rendering until the game ends.
        
        Returns:
            str: Status message indicating successful execution.
        """
        # Main game loop
        while self._running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Render display
            self._render_display()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        return "Game ended successfully"