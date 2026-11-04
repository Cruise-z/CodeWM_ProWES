"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_initialization():
    """Test that the game initializes correctly with given parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_bird_initialization():
    """Test that the bird initializes correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that the bird flaps correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that the bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test that the bird updates its position correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x = bird.x
    initial_y = bird.y
    initial_velocity = bird.vy
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test that the bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that the pipe initializes correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that the pipe moves correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test that the pipe gap bounds are calculated correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that the pipe body regions are calculated correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_add_pipe():
    """Test that pipes are added correctly to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_step_without_collision():
    """Test a game step without any collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    initial_pipe_x = game.pipes[0].x
    
    # Take a step
    game.step()
    
    # Check that bird has moved due to gravity
    assert game.bird.y != initial_bird_y
    assert game.bird.vy != initial_bird_vy
    assert game.pipes[0].x == initial_pipe_x - game.pipe_speed
    assert game.score == 0
    assert game.state == 'running'


def test_bird_hits_boundary_top():
    """Test that the bird hits the top boundary."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    bird = Bird(x=100, y=0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True


def test_bird_hits_boundary_bottom():
    """Test that the bird hits the bottom boundary."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    bird = Bird(x=100, y=600, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True


def test_bird_not_hitting_boundaries():
    """Test that the bird does not hit boundaries when inside the world."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is False


def test_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles that intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles that don't intersect
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False
    
    # Rectangles sharing an edge
    rect1 = (0, 0, 5, 5)
    rect2 = (5, 0, 10, 5)
    assert rects_intersect(rect1, rect2) is False


def test_bird_hits_pipe_upper():
    """Test that the bird hits the upper part of the pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320, y=150, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_hits_pipe_lower():
    """Test that the bird hits the lower part of the pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320, y=450, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_passes_pipe_no_score():
    """Test that bird passing a pipe doesn't score if already scored."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=370, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    pipe.scored = True
    
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_bird_passes_pipe_and_scores():
    """Test that bird passing a pipe scores once."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move pipe to the right so bird passes it
    game.pipes[0].x = 290
    
    # Set bird's position so it passes the pipe
    game.bird.x = 320
    game.bird.y = 300
    
    # Reset score to zero before stepping
    game.score = 0
    
    # Take a step
    game.step()
    
    # Check that score increased by 1
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_over_on_boundary_collision():
    """Test that game goes into game_over state when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.bird.y = 0  # Set bird at top boundary
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_over_on_pipe_collision():
    """Test that game goes into game_over state when bird hits pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320
    game.bird.y = 150
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_reset_game():
    """Test that resetting the game restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Modify game state
    game.bird.y = 100
    game.bird.x = 200
    game.bird.vy = 5.0
    game.score = 10
    game.state = 'game_over'
    
    # Reset game
    game.reset()
    
    # Check that initial conditions are restored
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_get_state():
    """Test that get_state returns correct information."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    expected_keys = {'score', 'state'}
    actual_keys = set(state.keys())
    
    assert expected_keys <= actual_keys
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_completion_when_no_active_pipes():
    """Test that game completes when there are no active pipes and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add and then remove a pipe (make it inactive)
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    pipe.active = False
    
    game.step()
    
    assert game.state == 'completed'