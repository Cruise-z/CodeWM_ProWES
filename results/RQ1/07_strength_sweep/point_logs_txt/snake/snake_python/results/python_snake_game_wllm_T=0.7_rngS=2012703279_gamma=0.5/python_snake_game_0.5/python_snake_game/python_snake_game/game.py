"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game state,
including handling user input, updating game objects, and rendering the game.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements on screen.
    """

    def __init__(self, width: int = 800, height: int = 600, grid_width: int = 40, 
                 grid_height: int = 30, segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            width: The width of the game window in pixels
            height: The height of the game window in pixels
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        # Game window dimensions
        self.width = width
        self.height = height
        
        # Game grid dimensions
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Colors
        self.BLACK = (0, 0, 0)
        self.WHITE = (255, 255, 255)
        self.GREEN = (0, 255, 0)
        self.RED = (255, 0, 0)

    def handle_input(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()

    def update(self) -> None:
        """
        Update game state.
        
        Updates the snake's position, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for self collision
        if Collision.check_self_collision(self.snake):
            self.game_over = True
            
        # Check for boundary collision
        if Collision.check_boundary_collision(
            self.snake, self.grid_width, self.grid_height, self.segment_size
        ):
            self.game_over = True

    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score on the game window.
        """
        # Fill the screen with black
        self.screen.fill(self.BLACK)
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                self.GREEN,
                self.snake.get_rect(segment)
            )
        
        # Draw food
        pygame.draw.rect(
            self.screen,
            self.RED,
            self.food.get_rect()
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, self.WHITE)
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, self.WHITE)
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, self.WHITE)
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.width//2, self.height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.width//2, self.height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()

    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * self.segment_size, 
                             self.grid_height // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food.generate_food()
        self.score = 0
        self.game_over = False

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input, updating
        game state, and rendering the display until the game is exited.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            
            # Control the game speed
            self.clock.tick(10)  # 10 FPS