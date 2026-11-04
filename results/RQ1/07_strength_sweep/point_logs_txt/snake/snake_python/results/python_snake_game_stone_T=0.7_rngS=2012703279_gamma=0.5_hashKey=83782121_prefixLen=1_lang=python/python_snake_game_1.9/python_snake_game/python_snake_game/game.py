"""
Game orchestration module for the Python Snake Game.

This module implements the Game class which manages the game lifecycle,
handles user input, updates game state, and renders the game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class handles the game loop, user input, game state updates,
    and rendering of game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of the grid cells in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Initialize pygame display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game elements
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width,
                         screen_height=screen_height)
        
        # Game state
        self.clock = pygame.time.Clock()
        self.grid_size = grid_size
        self.speed = initial_speed
        self.score = 0
        self.game_over = False
        
        # Colors
        self.BLACK = (0, 0, 0)
        self.WHITE = (255, 255, 255)
        self.GREEN = (0, 255, 0)
        self.RED = (255, 0, 0)

    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction,
        preventing 180-degree turns.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.grid_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.grid_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.grid_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.grid_size, 0))

    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        
        Checks for food collection and self-collision, updates score and
        game status accordingly.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.reset()
            self.score += 1
            
        # Check for self collision
        if Collision.check_self_collision(self.snake):
            self.game_over = True

    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score on the game surface.
        """
        # Fill the screen with black background
        self.screen.fill(self.BLACK)
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                self.GREEN,
                pygame.Rect(segment[0], segment[1], self.grid_size, self.grid_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            self.RED,
            pygame.Rect(food_pos[0], food_pos[1], self.grid_size, self.grid_size)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, self.WHITE)
        self.screen.blit(score_text, (10, 10))
        
        # Display game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, self.WHITE)
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            
            restart_font = pygame.font.Font(None, 24)
            restart_text = restart_font.render("Press R to restart or Q to quit", True, self.WHITE)
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 50))
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()

    def handle_game_over_input(self) -> None:
        """
        Handle input during game over state.
        
        Allows player to restart or quit the game.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_r:
                    # Restart the game
                    self.restart_game()
                elif event.key == pygame.K_q:
                    # Quit the game
                    self.game_over = True

    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake.reset()
        self.food.reset()
        self.score = 0
        self.game_over = False

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game loop timing, input handling, state updates,
        and rendering until the game ends.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        running = True
        while running:
            # Handle input
            if self.game_over:
                self.handle_game_over_input()
            else:
                self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(self.speed)
            
            # Check if user wants to quit
            if self.game_over and not self.game_over:
                running = False
                
        return "game_over" if self.game_over else "quit"