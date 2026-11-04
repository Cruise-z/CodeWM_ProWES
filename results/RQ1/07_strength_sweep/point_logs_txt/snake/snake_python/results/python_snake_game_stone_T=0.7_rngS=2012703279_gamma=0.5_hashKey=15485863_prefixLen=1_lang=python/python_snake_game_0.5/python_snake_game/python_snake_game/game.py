"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

import pygame
from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input,
    updates game objects, and renders the game screen.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Screen dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Grid dimensions
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize game objects
        initial_snake_position = [(100, 100), (80, 100), (60, 100)]
        self._snake = Snake(initial_snake_position, segment_size)
        self._food = Food(grid_width, grid_height, segment_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def _handle_input(self) -> None:
        """
        Handle user input for snake direction changes.
        
        Processes keyboard events to change the snake's movement direction.
        """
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
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Get snake head rectangle for collision checks
        head_rect = self._snake.get_rect(self._snake.head)
        
        # Check boundary collision
        if Collision.check_boundary_collision(
            head_rect, self._screen_width, self._screen_height
        ):
            self._game_over = True
            return
            
        # Check self collision
        if Collision.check_self_collision(
            head_rect, self._snake.segments
        ):
            self._game_over = True
            return
            
        # Check food collision
        food_rect = self._food.get_rect()
        if Collision.check_collision(head_rect, food_rect):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw food
        food_rect = self._food.get_rect()
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw snake
        for segment in self._snake.segments:
            segment_rect = self._snake.get_rect(segment)
            pygame.draw.rect(self._screen, (0, 255, 0), segment_rect)
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input,
        updating game state, and rendering the display until the game ends.
        """
        running = True
        while running and not self._game_over:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Display game over message
        if self._game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait for a key press before quitting
            waiting = True
            while waiting:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        waiting = False
                    elif event.type == pygame.KEYDOWN:
                        waiting = False